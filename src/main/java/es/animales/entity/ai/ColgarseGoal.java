package es.animales.entity.ai;

import es.animales.entity.MurcielagoBase;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/** Busca un techo cercano, vuela hasta él y se queda colgado un buen rato (más de día). Se suelta si lo golpean o se le acercan. */
public class ColgarseGoal extends Goal {
	private static final int RADIO = 6, ALTO = 10;
	private final MurcielagoBase bicho;
	private @Nullable BlockPos techo;
	private int ticks;

	public ColgarseGoal(final MurcielagoBase bicho) {
		this.bicho = bicho;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
	}

	@Override
	public boolean canUse() {
		if (this.bicho.getTarget() != null || this.bicho.isOrderedToSit() || this.bicho.isPassenger() || this.bicho.isInWater()
				|| this.bicho.getRandom().nextInt(reducedTickDelay(this.bicho.level().isBrightOutside() ? 120 : 500)) != 0) {
			return false;
		}
		this.techo = this.buscarTecho();
		return this.techo != null && !this.asustado();
	}

	private @Nullable BlockPos buscarTecho() {
		Level nivel = this.bicho.level();
		var azar = this.bicho.getRandom();
		for (int k = 0; k < 8; k++) {
			BlockPos p = this.bicho.blockPosition().offset(azar.nextInt(2 * RADIO + 1) - RADIO, 0, azar.nextInt(2 * RADIO + 1) - RADIO);
			for (int y = 0; y < ALTO && nivel.isEmptyBlock(p); y++, p = p.above()) {
				if (y > 0 && this.sirve(p.above())) {
					return p.above();
				}
			}
		}
		return null;
	}

	private boolean sirve(final BlockPos p) {
		var b = this.bicho.level().getBlockState(p);
		return b.isFaceSturdy(this.bicho.level(), p, Direction.DOWN) || this.bicho.enHojas() && b.is(net.minecraft.tags.BlockTags.LEAVES);
	}

	private boolean asustado() {
		Player p = this.bicho.level().getNearestPlayer(this.bicho, 3.5);
		return p != null && !p.isSpectator() && !p.isShiftKeyDown() && !this.bicho.isTame();
	}

	private Vec3 sitio() {
		return new Vec3(this.techo.getX() + 0.5, this.techo.getY() - this.bicho.getBbHeight() - 0.01, this.techo.getZ() + 0.5);
	}

	@Override
	public void start() {
		Vec3 s = this.sitio();
		this.ticks = 200;
		this.bicho.getNavigation().moveTo(s.x, s.y - 0.3, s.z, 1.0);
	}

	@Override
	public boolean canContinueToUse() {
		return this.techo != null && --this.ticks > 0 && this.bicho.hurtTime == 0 && this.bicho.getTarget() == null && this.sirve(this.techo) && !this.asustado();
	}

	@Override
	public boolean requiresUpdateEveryTick() { return true; }

	@Override
	public void tick() {
		Vec3 s = this.sitio(), aqui = this.bicho.position();
		if (this.bicho.colgado()) {
			this.bicho.setDeltaMovement(Vec3.ZERO);
			this.bicho.setPos(s.x, s.y, s.z);
			return;
		}
		if (aqui.distanceToSqr(s) < 0.5) {
			this.bicho.getNavigation().stop();
			this.bicho.colgar(true);
			this.bicho.setNoGravity(true);
			this.ticks = 600 + this.bicho.getRandom().nextInt(1800);
		} else if (this.bicho.getNavigation().isDone()) {   // el último tramo, derecho
			this.bicho.setDeltaMovement(s.subtract(aqui).normalize().scale(0.12));
		}
	}

	@Override
	public void stop() {
		this.bicho.colgar(false);
		this.bicho.getNavigation().stop();
		this.techo = null;
	}
}
