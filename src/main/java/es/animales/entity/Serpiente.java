package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Serpiente de cascabel: agresiva. Avisa haciendo sonar el cascabel enroscada; si te acercas más, muerde y envenena. */
public class Serpiente extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 0.7F, 0.0F);
	private int cascabel;

	public Serpiente(final EntityType<? extends Serpiente> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 2.0).add(Attributes.FOLLOW_RANGE, 8.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.6; }

	/** Solo ataca si el jugador se acerca demasiado; antes avisa. */
	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return this.distanceTo(objetivo) < 3.5;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		Player p = level.getNearestPlayer(this, 7.0);
		boolean amenaza = p != null && !p.isCreative() && !p.isSpectator() && this.getTarget() == null;
		this.cascabel = amenaza ? Math.min(this.cascabel + 1, 20) : Math.max(this.cascabel - 1, 0);
		if (amenaza) {
			this.getNavigation().stop();
			this.getLookControl().setLookAt(p);
			if (this.tickCount % 4 == 0) {
				this.playSound(SoundEvents.SILVERFISH_AMBIENT, 0.6F, 2.0F);
			}
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 160, 1), this);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.cascabel > 5 ? 1.0F : 0.0F;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.EGG);
	}
}
