package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.world.entity.ai.goal.Goal;

/** Las crías juegan: persiguen a otra cría de su especie dando saltitos. */
public class JugarGoal extends Goal {
	private final AnimalBase cria;
	private AnimalBase amiga;
	private int ticks;

	public JugarGoal(final AnimalBase cria) {
		this.cria = cria;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
	}

	@Override
	public boolean canUse() {
		if (!this.cria.isBaby() || this.cria.isOrderedToSit() || this.cria.getRandom().nextInt(200) != 0) {
			return false;
		}
		List<? extends AnimalBase> otras = this.cria.level().getEntitiesOfClass(AnimalBase.class,
			this.cria.getBoundingBox().inflate(10.0, 4.0, 10.0),
			o -> o != this.cria && o.isBaby() && o.getType() == this.cria.getType());
		if (otras.isEmpty()) {
			return false;
		}
		this.amiga = otras.get(this.cria.getRandom().nextInt(otras.size()));
		return true;
	}

	@Override
	public void start() {
		this.ticks = 100 + this.cria.getRandom().nextInt(80);
	}

	@Override
	public boolean canContinueToUse() {
		return --this.ticks > 0 && this.cria.isBaby() && this.amiga.isAlive() && this.cria.hurtTime == 0;
	}

	@Override
	public void tick() {
		this.cria.getLookControl().setLookAt(this.amiga);
		if (this.ticks % 10 == 0) {
			this.cria.getNavigation().moveTo(this.amiga, 1.3);
		}
		if (this.ticks % 17 == 0 && this.cria.onGround()) {
			this.cria.getJumpControl().jump();
		}
	}

	@Override
	public void stop() {
		this.cria.getNavigation().stop();
	}
}
