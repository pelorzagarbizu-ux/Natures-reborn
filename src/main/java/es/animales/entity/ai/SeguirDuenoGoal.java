package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import java.util.EnumSet;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

/** Seguir al dueño que vale para todos (también anfibios): anda hacia él y, si se queda muy lejos, se teletransporta. */
public class SeguirDuenoGoal extends Goal {
	private final AnimalBase mob;
	private final double velocidad;
	private final float lejos;
	private final float cerca;
	private int recalcular;

	public SeguirDuenoGoal(final AnimalBase mob, final double velocidad, final float lejos, final float cerca) {
		this.mob = mob;
		this.velocidad = velocidad;
		this.lejos = lejos;
		this.cerca = cerca;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
	}

	private LivingEntity dueno() {
		return this.mob.getOwner() instanceof LivingEntity d && d.isAlive() && !d.isSpectator() ? d : null;
	}

	@Override
	public boolean canUse() {
		LivingEntity d = this.dueno();
		return d != null && !this.mob.isOrderedToSit() && !this.mob.subidoAlDueno() && this.mob.distanceToSqr(d) > this.lejos * this.lejos;
	}

	@Override
	public boolean canContinueToUse() {
		LivingEntity d = this.dueno();
		return d != null && !this.mob.isOrderedToSit() && !this.mob.subidoAlDueno() && !this.mob.getNavigation().isDone()
			&& this.mob.distanceToSqr(d) > this.cerca * this.cerca;
	}

	@Override
	public void start() {
		this.recalcular = 0;
	}

	@Override
	public void stop() {
		this.mob.getNavigation().stop();
	}

	/** Salta junto al dueño solo a un sitio seguro (antes podía aparecer dentro de un bloque o en otra dimensión y morir). */
	private void teletransportar(final LivingEntity d) {
		if (d.level() != this.mob.level()) {
			return;
		}
		var level = this.mob.level();
		for (int i = 0; i < 12; i++) {
			int dx = this.mob.getRandom().nextIntBetweenInclusive(-3, 3), dz = this.mob.getRandom().nextIntBetweenInclusive(-3, 3);
			if (Math.abs(dx) < 2 && Math.abs(dz) < 2) {
				continue;
			}
			for (int dy = 1; dy >= -1; dy--) {
				net.minecraft.core.BlockPos p = d.blockPosition().offset(dx, dy, dz);
				if (!level.getBlockState(p.below()).isFaceSturdy(level, p.below(), net.minecraft.core.Direction.UP)) {
					continue;
				}
				net.minecraft.world.phys.Vec3 destino = new net.minecraft.world.phys.Vec3(p.getX() + 0.5, p.getY(), p.getZ() + 0.5);
				if (level.noCollision(this.mob, this.mob.getBoundingBox().move(destino.subtract(this.mob.position())))) {
					this.mob.snapTo(destino.x, destino.y, destino.z, this.mob.getYRot(), this.mob.getXRot());
					this.mob.getNavigation().stop();
					return;
				}
			}
		}
	}

	@Override
	public void tick() {
		LivingEntity d = this.dueno();
		if (d == null) {
			return;
		}
		this.mob.getLookControl().setLookAt(d, 10.0F, this.mob.getMaxHeadXRot());
		if (--this.recalcular <= 0) {
			this.recalcular = 10;
			if (this.mob.distanceToSqr(d) > 144.0) {
				this.teletransportar(d);
			} else {
				this.mob.getNavigation().moveTo(d, this.velocidad);
			}
		}
	}
}
