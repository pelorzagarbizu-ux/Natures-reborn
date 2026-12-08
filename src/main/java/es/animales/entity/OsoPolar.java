package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Oso polar: el mayor carnívoro de tierra. Nada muy bien y caza focas y peces. Neutral con el jugador,
 * pero una osa con crías ataca si te acercas. Cuando se enfada se levanta sobre las patas traseras y ruge.
 */
public class OsoPolar extends AnimalBase {
	public static final int ESP_RUGIR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.8F, 0.1F);
	private int erguido;

	public OsoPolar(final EntityType<? extends OsoPolar> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.26)
			.add(Attributes.ATTACK_DAMAGE, 8.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.5).add(Attributes.FOLLOW_RANGE, 24.0)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override public int getMaxAirSupply() { return 1200; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Foca.class, 40, true, false, (t, l) -> !this.isBaby()));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, AbstractFish.class, 40, true, false, (t, l) -> this.isInWater()));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, net.minecraft.world.entity.player.Player.class, 10, true, false,
			(t, l) -> !this.isBaby() && !Util.cerca(this, OsoPolar.class, 8).stream().filter(o -> o.isBaby()).toList().isEmpty()));
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float amount) {
		boolean r = super.hurtServer(level, source, amount);
		if (r && this.erguido == 0 && !this.isInWater()) {
			this.erguido = 40;
			this.animacionEspecial(ESP_RUGIR);
			this.playSound(SoundEvents.POLAR_BEAR_WARNING, 1.5F, 0.8F);
		}
		return r;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.erguido > 0) {
			this.erguido--;
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.erguido > 0 ? 1.0F : 0.0F;   // de pie
			case 2 -> this.isInWater() ? 1.0F : 0.0F;   // nadando
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SALMON) || s.is(Items.COD) || s.is(es.animales.ModItems.PESCADO_ASADO);
	}
}
