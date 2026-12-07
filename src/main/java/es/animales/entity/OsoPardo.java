package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Oso pardo: agresivo. Al verte se alza sobre las patas traseras y ruge; luego carga y da zarpazos que empujan lejos. */
public class OsoPardo extends AnimalBase {
	public static final int ESP_ALZARSE = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.8F, 0.2F);
	private int alzado;

	public OsoPardo(final EntityType<? extends OsoPardo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.26)
			.add(Attributes.ATTACK_DAMAGE, 8.0).add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.FOLLOW_RANGE, 20.0)
			.add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.35; }

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.alzado = 40;
		this.animacionEspecial(ESP_ALZARSE);
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 1.8F, 0.75F);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.alzado > 0) {
			this.alzado--;
			this.getNavigation().stop();
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 0.8F, 1.0F);
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SALMON) || s.is(Items.SWEET_BERRIES) || s.is(Items.HONEY_BOTTLE);
	}
}
