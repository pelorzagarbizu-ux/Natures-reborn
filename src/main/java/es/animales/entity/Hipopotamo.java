package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Hipopótamo: neutral pero territorial. Tranquilo en el agua, bosteza enseñando los colmillos; si te acercas demasiado, carga. */
public class Hipopotamo extends AnimalBase {
	public static final int ESP_BOSTEZO = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH,
		SoundEvents.RAVAGER_STEP, 0.7F, 0.2F);
	private int molestia;

	public Hipopotamo(final EntityType<? extends Hipopotamo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 9.0).add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
			.add(Attributes.ARMOR, 4.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override protected double velocidadAtaque() { return 1.4; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_BOSTEZO, 40, 500, m -> true,
			m -> { if (m.tickCount % 40 == 5) m.playSound(SoundEvents.SNIFFER_HAPPY, 1.0F, 0.5F); }));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		// territorial: si un jugador se queda muy cerca mientras está en el agua, se enfada
		if (this.getTarget() == null && this.isInWater() && !this.isBaby() && level.getDifficulty() != Difficulty.PEACEFUL) {
			Player p = level.getNearestPlayer(this, 4.0);
			if (p != null && !p.isCreative() && !p.isSpectator()) {
				if (++this.molestia == 20) {
					this.animacionEspecial(ESP_BOSTEZO);
					this.playSound(SoundEvents.RAVAGER_ROAR, 1.0F, 0.8F);
				} else if (this.molestia > 50) {
					this.setTarget(p);
				}
			} else {
				this.molestia = Math.max(0, this.molestia - 1);
			}
		}
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.molestia = 0;
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MELON_SLICE) || s.is(Items.WHEAT);
	}
}
