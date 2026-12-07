package es.animales.entity.ai;

import es.animales.entity.AnimalBase;
import java.util.EnumSet;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.world.entity.ai.goal.Goal;

/**
 * Una acción que el animal hace de vez en cuando estando tranquilo: se para, lanza su animación
 * especial y, si hace falta, hace algo en cada tick (partículas, sonidos...).
 */
public class AccionQuietaGoal extends Goal {
	private final AnimalBase mob;
	private final int especial;
	private final int duracion;
	private final int probabilidad;
	private final Predicate<AnimalBase> condicion;
	private final Consumer<AnimalBase> cadaTick;
	private int restante;

	public AccionQuietaGoal(final AnimalBase mob, final int especial, final int duracion, final int unaDeCada,
			final Predicate<AnimalBase> condicion, final Consumer<AnimalBase> cadaTick) {
		this.mob = mob;
		this.especial = especial;
		this.duracion = duracion;
		this.probabilidad = unaDeCada;
		this.condicion = condicion;
		this.cadaTick = cadaTick;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
	}

	@Override
	public boolean canUse() {
		return this.mob.getTarget() == null && !this.mob.isInWater() && this.mob.onGround()
			&& this.mob.getRandom().nextInt(this.probabilidad) == 0 && this.condicion.test(this.mob);
	}

	@Override
	public void start() {
		this.restante = this.duracion;
		this.mob.getNavigation().stop();
		this.mob.animacionEspecial(this.especial);
	}

	@Override
	public boolean canContinueToUse() {
		return this.restante > 0 && this.mob.getTarget() == null && this.mob.hurtTime == 0;
	}

	@Override
	public void tick() {
		this.restante--;
		this.cadaTick.accept(this.mob);
	}

	@Override
	public boolean requiresUpdateEveryTick() {
		return true;
	}
}
