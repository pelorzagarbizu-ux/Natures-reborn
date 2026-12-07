package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Tigre: agresivo y solitario. Acecha agachado, ruge al verte y se lanza de un salto. */
public class Tigre extends AnimalBase {
	public static final int ESP_RUGIDO = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.POLAR_BEAR_HURT,
		SoundEvents.POLAR_BEAR_DEATH, null, 0.55F, 0.0F);

	public Tigre(final EntityType<? extends Tigre> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes()
			.add(Attributes.MAX_HEALTH, 30.0)
			.add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 7.0)
			.add(Attributes.FOLLOW_RANGE, 24.0)
			.add(Attributes.KNOCKBACK_RESISTANCE, 0.3);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double velocidadAtaque() { return 1.45; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new LeapAtTargetGoal(this, 0.45F));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_RUGIDO);
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 1.6F, 0.6F);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 0.6F, 0.9F);
	}

	@Override
	public int getAmbientSoundInterval() { return 240; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.PORKCHOP) || s.is(Items.MUTTON);
	}
}
