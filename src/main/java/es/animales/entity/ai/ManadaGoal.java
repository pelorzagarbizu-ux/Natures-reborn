package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

/** Los animales de la misma especie no se desperdigan: el que se queda lejos vuelve con el grupo. */
public class ManadaGoal extends Goal {
	private final AnimalBase animal;
	private Vec3 centro;
	private int ticks;

	public ManadaGoal(final AnimalBase animal) {
		this.animal = animal;
		this.setFlags(EnumSet.of(Flag.MOVE));
	}

	@Override
	public boolean canUse() {
		if (this.animal.isTame() || this.animal.isLeashed() || this.animal.isPassenger() || this.animal.getRandom().nextInt(80) != 0) {
			return false;
		}
		List<? extends AnimalBase> grupo = this.animal.level().getEntitiesOfClass(AnimalBase.class,
			this.animal.getBoundingBox().inflate(24.0, 8.0, 24.0), o -> o != this.animal && o.getType() == this.animal.getType());
		if (grupo.isEmpty()) {
			return false;
		}
		Vec3 suma = Vec3.ZERO;
		for (AnimalBase o : grupo) {
			suma = suma.add(o.position());
		}
		this.centro = suma.scale(1.0 / grupo.size());
		return this.animal.position().distanceToSqr(this.centro) > 64.0;
	}

	@Override
	public void start() {
		this.ticks = 200;
		this.animal.getNavigation().moveTo(this.centro.x, this.centro.y, this.centro.z, 1.0);
	}

	@Override
	public boolean canContinueToUse() {
		return --this.ticks > 0 && !this.animal.getNavigation().isDone() && this.animal.position().distanceToSqr(this.centro) > 16.0;
	}

	@Override
	public void stop() {
		this.animal.getNavigation().stop();
	}
}
