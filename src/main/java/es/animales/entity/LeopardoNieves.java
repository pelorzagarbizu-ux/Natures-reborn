package es.animales.entity;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Leopardo de las nieves: agresivo y sigiloso. Acecha pegado a la nieve, salta desde lejos y no recibe daño por caída. */
public class LeopardoNieves extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH,
		null, 0.8F, 0.0F);

	public LeopardoNieves(final EntityType<? extends LeopardoNieves> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.32)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 24.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0)
			.add(Attributes.JUMP_STRENGTH, 0.6).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double distanciaAtaque() { return 6.0; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new LeapAtTargetGoal(this, 0.55F));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.playSound(SoundEvents.OCELOT_HURT, 0.6F, 0.5F);
	}

	@Override
	public int getAmbientSoundInterval() { return 300; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MUTTON) || s.is(Items.RABBIT);
	}
}
