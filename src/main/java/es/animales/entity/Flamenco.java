package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Flamenco: pacífico, en bandada. Descansa sobre una pata y filtra comida metiendo la cabeza en el agua. */
public class Flamenco extends AnimalBase {
	public static final int ESP_FILTRAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH,
		SoundEvents.PARROT_STEP, 0.65F, 0.15F);
	private int quietoTicks;

	public Flamenco(final EntityType<? extends Flamenco> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.22);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_FILTRAR, 60, 200, AnimalBase::isInWater, m -> {
			if (m.level() instanceof ServerLevel sl && m.tickCount % 5 == 0) {
				double a = Math.toRadians(m.getYRot());
				sl.sendParticles(ParticleTypes.BUBBLE, m.getX() - Math.sin(a) * 0.7, m.getY() + 0.1, m.getZ() + Math.cos(a) * 0.7, 3, 0.1, 0.05, 0.1, 0.02);
			}
		}));
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			this.quietoTicks = this.getDeltaMovement().horizontalDistanceSqr() < 0.0002 ? this.quietoTicks + 1 : 0;
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		// a los 4 segundos quieto, recoge una pata (y la vuelve a bajar de vez en cuando)
		return i == 1 && this.quietoTicks > 80 && (this.quietoTicks / 400) % 3 != 2 ? 1.0F : 0.0F;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.TROPICAL_FISH);
	}
}
