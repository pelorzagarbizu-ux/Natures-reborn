package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import es.animales.entity.Util;
import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/** Busca una rama baja, se sube y se queda colgado de ella por la cola un buen rato. */
public class RamaGoal extends Goal {
	private static final int RADIO = 7, ALTO = 6;
	private final AnimalBase bicho;
	private final int unaDeCada;
	/** Bloques que mide colgado, de la punta de la cola a la cabeza. */
	private final double colgando;
	private @Nullable BlockPos suelo, rama;
	private int ticks, dura;
	private boolean subiendo, colgado;

	public RamaGoal(final AnimalBase bicho, final double colgando, final int unaDeCada) {
		this.bicho = bicho;
		this.colgando = colgando;
		this.unaDeCada = unaDeCada;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
	}

	public static boolean rama(final Level nivel, final BlockPos p) {
		return nivel.getBlockState(p).is(BlockTags.LEAVES) || nivel.getBlockState(p).is(BlockTags.LOGS);
	}

	@Override
	public boolean canUse() {
		int una = Util.esDeDia(this.bicho.level()) ? this.unaDeCada : this.unaDeCada * 4;   // de día duerme así
		if (this.bicho.isBaby() || this.bicho.getTarget() != null || this.bicho.isInWater() || !this.bicho.onGround() || this.bicho.getRandom().nextInt(reducedTickDelay(una)) != 0) {
			return false;
		}
		Level nivel = this.bicho.level();
		var azar = this.bicho.getRandom();
		int minimo = (int) Math.ceil(this.colgando + 0.2);
		for (int k = 0; k < 40; k++) {
			BlockPos s = this.bicho.blockPosition().offset(azar.nextInt(2 * RADIO + 1) - RADIO, azar.nextInt(3) - 1, azar.nextInt(2 * RADIO + 1) - RADIO);
			if (!nivel.getBlockState(s.below()).isFaceSturdy(nivel, s.below(), Direction.UP)) {
				continue;
			}
			for (int y = 0; y <= ALTO; y++) {
				BlockPos p = s.above(y);
				if (rama(nivel, p)) {
					if (y >= minimo) {
						this.suelo = s;
						this.rama = p;
						return true;
					}
					break;
				}
				if (!nivel.getBlockState(p).isAir()) {
					break;
				}
			}
		}
		return false;
	}

	@Override
	public void start() {
		this.ticks = 0;
		this.subiendo = this.colgado = false;
		this.dura = 400 + this.bicho.getRandom().nextInt(900);
		this.bicho.terminarAccion();
		this.bicho.getNavigation().moveTo(this.suelo.getX() + 0.5, this.suelo.getY(), this.suelo.getZ() + 0.5, 1.0);
	}

	@Override public boolean requiresUpdateEveryTick() { return true; }

	@Override
	public boolean canContinueToUse() {
		return this.rama != null && this.bicho.hurtTime == 0 && this.bicho.getTarget() == null && rama(this.bicho.level(), this.rama) && this.ticks < (this.colgado ? this.dura : 260);
	}

	@Override
	public void tick() {
		this.ticks++;
		Vec3 aqui = this.bicho.position(), meta = new Vec3(this.rama.getX() + 0.5, this.rama.getY() - this.colgando, this.rama.getZ() + 0.5);
		if (!this.subiendo) {
			if (aqui.multiply(1, 0, 1).distanceToSqr(meta.multiply(1, 0, 1)) < 0.35) {
				this.bicho.getNavigation().stop();
				this.subiendo = true;
				this.bicho.trepar(true, false);
				this.bicho.setNoGravity(true);
			} else if (this.bicho.getNavigation().isDone()) {
				this.bicho.getMoveControl().setWantedPosition(meta.x, aqui.y, meta.z, 1.0);
			}
			return;
		}
		double y = Math.min(meta.y, aqui.y + 0.07);
		this.bicho.setDeltaMovement(Vec3.ZERO);
		this.bicho.setPos(aqui.x + (meta.x - aqui.x) * 0.2, y, aqui.z + (meta.z - aqui.z) * 0.2);
		this.bicho.resetFallDistance();
		if (!this.colgado && y >= meta.y - 0.001) {
			this.colgado = true;
			this.ticks = 0;
			this.bicho.trepar(true, true);   // agarrado y suelto a la vez: colgando
		}
	}

	@Override
	public void stop() {
		this.bicho.trepar(false, false);
		this.bicho.setNoGravity(false);
		this.bicho.getNavigation().stop();
		this.rama = this.suelo = null;
	}
}
