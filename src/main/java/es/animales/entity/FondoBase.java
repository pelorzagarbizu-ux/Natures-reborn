package es.animales.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Los que viven en el mar pero no nadan: caminan por el fondo y, si no hay fondo, se hunden. */
public abstract class FondoBase extends AnimalBase {
	protected FondoBase(final EntityType<? extends FondoBase> type, final Level level) {
		super(type, level);
		this.moveControl = new MoveControl(this);
		this.lookControl = new LookControl(this);
	}

	@Override protected boolean acuatico() { return true; }

	@Override
	protected PathNavigation createNavigation(final Level level) {
		GroundPathNavigation nav = new GroundPathNavigation(this, level);
		nav.setCanFloat(false);
		return nav;
	}

	/** Lo que agarra al suelo al andar bajo el agua. */
	protected float agarre() { return 0.32F; }

	@Override
	protected void travelInWater(final Vec3 input, final double baseGravity, final boolean isFalling, final double oldY) {
		this.moveRelative(this.onGround() ? this.getSpeed() * this.agarre() : 0.01F, input);
		this.move(MoverType.SELF, this.getDeltaMovement());
		Vec3 v = this.getDeltaMovement();
		this.setDeltaMovement(v.x * 0.7, v.y * 0.85 - 0.03, v.z * 0.7);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new RandomStrollGoal(this, 1.0, 60));
	}
}
