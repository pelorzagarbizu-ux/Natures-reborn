package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import java.util.EnumSet;
import java.util.function.BiPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/** Insectos: vuelan hasta algo que les gusta (una flor, un junco) o hasta alguien que está muy quieto, y se quedan posados encima un rato. */
public class PosarseGoal extends Goal {
	private final AnimalBase bicho;
	private final int unaDeCada;
	private final boolean enGente;
	private final BiPredicate<Level, BlockPos> sitio;
	private @Nullable BlockPos bloque;
	private @Nullable Player persona;
	private Vec3 dondeEstaba = Vec3.ZERO;
	private int ticks, posado, dura;

	public PosarseGoal(final AnimalBase bicho, final int unaDeCada, final boolean enGente, final BiPredicate<Level, BlockPos> sitio) {
		this.bicho = bicho;
		this.unaDeCada = unaDeCada;
		this.enGente = enGente;
		this.sitio = sitio;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
	}

	private boolean quieta(final Player p) {
		return p.isAlive() && !p.isSpectator() && !p.isSprinting() && p.level() == this.bicho.level() && p.position().distanceToSqr(this.dondeEstaba) < 0.02;
	}

	@Override
	public boolean canUse() {
		if (this.bicho.isBaby() || this.bicho.hurtTime > 0 || this.bicho.getRandom().nextInt(reducedTickDelay(this.unaDeCada)) != 0) {
			return false;
		}
		this.bloque = null;
		this.persona = null;
		var azar = this.bicho.getRandom();
		if (this.enGente && azar.nextInt(3) == 0) {
			Player p = this.bicho.level().getNearestPlayer(this.bicho, 9);
			if (p != null && !p.isSpectator() && p.getDeltaMovement().horizontalDistanceSqr() < 0.001 && !p.isSprinting()) {
				this.persona = p;
				this.dondeEstaba = p.position();
				return true;
			}
		}
		BlockPos aqui = this.bicho.blockPosition();
		for (int k = 0; k < 90; k++) {
			BlockPos p = aqui.offset(azar.nextInt(17) - 8, azar.nextInt(11) - 7, azar.nextInt(17) - 8);
			if (this.sitio.test(this.bicho.level(), p) && this.bicho.level().getBlockState(p.above()).isAir()) {
				this.bloque = p;
				return true;
			}
		}
		return false;
	}

	/** Encima de la flor (según lo alta que sea) o de la cabeza. */
	private Vec3 punto() {
		if (this.persona != null) {
			return new Vec3(this.persona.getX(), this.persona.getY() + this.persona.getBbHeight() + 0.02, this.persona.getZ());
		}
		var estado = this.bicho.level().getBlockState(this.bloque);
		var forma = estado.getShape(this.bicho.level(), this.bloque);
		return new Vec3(this.bloque.getX() + 0.5, this.bloque.getY() + (forma.isEmpty() ? 1.0 : forma.max(net.minecraft.core.Direction.Axis.Y)), this.bloque.getZ() + 0.5);
	}

	@Override
	public void start() {
		this.ticks = this.posado = 0;
		this.dura = 160 + this.bicho.getRandom().nextInt(260);
		this.bicho.terminarAccion();
		Vec3 p = this.punto();
		this.bicho.getNavigation().moveTo(p.x, p.y + 0.6, p.z, 1.1);
	}

	@Override public boolean requiresUpdateEveryTick() { return true; }

	@Override
	public boolean canContinueToUse() {
		return this.bicho.hurtTime == 0 && this.ticks < 200 && this.posado < this.dura
			&& (this.persona != null ? this.quieta(this.persona) : this.bloque != null && this.sitio.test(this.bicho.level(), this.bloque));
	}

	@Override
	public void tick() {
		Vec3 p = this.punto();
		if (this.posado > 0) {
			this.posado++;
			this.bicho.setDeltaMovement(Vec3.ZERO);
			this.bicho.setPos(p.x, p.y, p.z);
			this.bicho.resetFallDistance();
			this.bicho.enFlor((net.minecraft.server.level.ServerLevel) this.bicho.level(), this.persona == null ? this.bloque : null, this.posado);
			return;
		}
		this.ticks++;
		double d = this.bicho.position().distanceToSqr(p);
		if (d < 0.12) {
			this.posado = 1;
			this.bicho.getNavigation().stop();
			this.bicho.posar(true);
			this.bicho.setNoGravity(true);
		} else if (d < 3.0 || this.bicho.getNavigation().isDone()) {   // el último tramo, en línea recta
			this.bicho.getNavigation().stop();
			Vec3 v = p.subtract(this.bicho.position());
			double l = v.length();
			this.bicho.setNoGravity(true);
			this.bicho.setDeltaMovement(this.bicho.getDeltaMovement().scale(0.6).add(v.scale(Math.min(0.06, l * 0.25) / Math.max(l, 0.01))));
			this.bicho.setYRot((float) (Math.atan2(v.z, v.x) * 180 / Math.PI) - 90F);
		}
	}

	@Override
	public void stop() {
		this.bicho.posar(false);
		this.bicho.setNoGravity(false);
		if (this.posado > 0) {   // despega
			this.bicho.setDeltaMovement(this.bicho.getDeltaMovement().add(0, 0.25, 0));
			this.bicho.terminarAccion();
		}
		this.bloque = null;
		this.persona = null;
	}
}
