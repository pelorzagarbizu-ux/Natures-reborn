package es.animales.entity.ai;

import java.util.EnumSet;
import java.util.function.BooleanSupplier;
import es.animales.entity.AnimalBase;
import net.minecraft.world.entity.ai.goal.Goal;

/** Se queda en su sitio mientras se cumpla algo (que no llueva, que dé el sol...) y durante un buen rato. */
public class QuietoGoal extends Goal {
	private final AnimalBase bicho;
	private final BooleanSupplier cuando;
	private final int unaDeCada, dura;
	private int queda;

	public QuietoGoal(final AnimalBase bicho, final int unaDeCada, final int dura, final BooleanSupplier cuando) {
		this.bicho = bicho;
		this.unaDeCada = unaDeCada;
		this.dura = dura;
		this.cuando = cuando;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
	}

	public boolean activo() { return this.queda > 0; }

	@Override
	public boolean canUse() {
		return this.bicho.onGround() && !this.bicho.isInWater() && !this.bicho.isBaby() && this.bicho.getTarget() == null && this.bicho.hurtTime == 0
			&& this.bicho.getRandom().nextInt(reducedTickDelay(this.unaDeCada)) == 0 && this.cuando.getAsBoolean();
	}

	@Override
	public void start() {
		this.queda = this.dura / 2 + this.bicho.getRandom().nextInt(this.dura);
		this.bicho.terminarAccion();
		this.bicho.getNavigation().stop();
	}

	@Override public boolean requiresUpdateEveryTick() { return true; }

	@Override
	public boolean canContinueToUse() {
		return this.queda > 0 && this.bicho.hurtTime == 0 && this.bicho.getTarget() == null && !this.bicho.isInWater() && this.cuando.getAsBoolean();
	}

	@Override public void tick() { this.queda--; }
	@Override public void stop() { this.queda = 0; }
}
