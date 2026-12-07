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
				this.mob.snapTo(d.getX(), d.getY(), d.getZ(), this.mob.getYRot(), this.mob.getXRot());
				this.mob.getNavigation().stop();
			} else {
				this.mob.getNavigation().moveTo(d, this.velocidad);
			}
		}
	}
}
