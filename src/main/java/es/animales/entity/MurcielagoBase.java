package es.animales.entity;

import es.animales.entity.ai.ColgarseGoal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/** Lo común de los murciélagos: revolotean y se cuelgan boca abajo del techo, envueltos en sus alas. */
public abstract class MurcielagoBase extends AnimalBase {
	private boolean colgado;

	protected MurcielagoBase(final EntityType<? extends MurcielagoBase> type, final Level level) {
		super(type, level);
	}

	public boolean colgado() { return this.colgado; }

	public void colgar(final boolean si) { this.colgado = si; }

	/** Los grandes se cuelgan también de las hojas de los árboles. */
	public boolean enHojas() { return false; }

	@Override
	protected void registerGoals() {
		super.registerGoals();
		this.goalSelector.addGoal(4, new ColgarseGoal(this));
	}

	/** 1 volando, 2 colgado. */
	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.colgado && !this.onGround() || i == 2 && this.colgado ? 1.0F : 0.0F;
	}
}
