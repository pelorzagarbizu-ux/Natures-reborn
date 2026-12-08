package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Gorila: neutral y muy fuerte. Anda sobre los nudillos. Antes de atacar se yergue y se golpea el pecho para
 * avisar; de vez en cuando lo hace también para marcar territorio. Los golpes empujan muy lejos.
 */
public class Gorila extends AnimalBase {
	public static final int ESP_PECHO = 0;
	public static final int ESP_COMER = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.6F, 0.2F);
	private int golpeando;

	public Gorila(final EntityType<? extends Gorila> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.24)
			.add(Attributes.ATTACK_DAMAGE, 9.0).add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PECHO, 40, 900, m -> true, Gorila::tamborear));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_COMER, 80, 400, m -> true, m -> {}));
	}

	private static void tamborear(final AnimalBase m) {
		if (m.tickCount % 5 == 0) {
			m.playSound(SoundEvents.NOTE_BLOCK_BASEDRUM.value(), 1.5F, 0.5F + m.getRandom().nextFloat() * 0.2F);
		}
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_PECHO);
		this.golpeando = 40;
		this.playSound(SoundEvents.RAVAGER_ROAR, 1.2F, 1.1F);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.golpeando > 0) {
			this.golpeando--;
			this.getNavigation().stop();
			tamborear(this);
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.golpeando > 0;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.APPLE);
	}
}
