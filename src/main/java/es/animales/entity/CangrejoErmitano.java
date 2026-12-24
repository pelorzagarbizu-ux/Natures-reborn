package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Cangrejo ermitaño: si te acercas se mete en casa. Cuando dos se encuentran, se cambian las conchas;
 * y si le das una de nautilo, también se muda.
 */
public class CangrejoErmitano extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 1.6F, 0.04F);
	public static final int ALZAR_PINZAS = 1, MIRAR_OJOS = 2, LIMPIAR_PINZA = 3, PATALEAR = 4, ASOMARSE = 5, SALUDAR = 6;
	public static final int ESP_MUDANZA = 0;
	private int escondido, mudanza, conchaNueva;

	public CangrejoErmitano(final EntityType<? extends CangrejoErmitano> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.17).add(Attributes.ATTACK_DAMAGE, 1.0).add(Attributes.ARMOR, 6.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	public boolean escondido() { return this.escondido > 0; }

	@Override
	public boolean isImmobile() { return super.isImmobile() || this.escondido > 0 || this.mudanza > 0; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.escondido > 0 ? 1.0F : 0.0F; }

	private void esconderse(final int ticks) {
		if (this.mudanza <= 0) {
			if (this.escondido <= 0) {
				this.playSound(SoundEvents.SHULKER_CLOSE, 0.3F, 1.9F);
				this.terminarAccion();
			}
			this.escondido = Math.max(this.escondido, ticks);
			this.getNavigation().stop();
		}
	}

	/** Aquí y no en la IA, que escondido la tiene parada. */
	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			return;
		}
		if (this.escondido > 0) {
			this.escondido--;
		}
		if (this.mudanza > 0 && --this.mudanza == 30) {
			this.fijarVariante(this.conchaNueva);
			this.playSound(SoundEvents.SHULKER_OPEN, 0.3F, 1.9F);
		}
	}

	/** Suelta la concha que lleva y se mete en la otra. */
	public void mudarse(final int concha) {
		this.escondido = 0;
		this.conchaNueva = concha;
		this.mudanza = 60;
		this.terminarAccion();
		this.animacionEspecial(ESP_MUDANZA);
	}

	/** Metido en casa casi no le entran los golpes. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, this.escondido > 0 && !(source.getEntity() instanceof GambaMantis) ? damage * 0.25F : damage);
		if (golpe && this.isAlive()) {
			this.esconderse(100);
		}
		return golpe;
	}

	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		ItemStack s = player.getItemInHand(hand);
		if (s.is(Items.NAUTILUS_SHELL) && this.mudanza <= 0) {
			if (!this.level().isClientSide()) {
				s.consume(1, player);
				this.mudarse((this.variante() + 1 + this.random.nextInt(3)) % 4);
			}
			return InteractionResult.SUCCESS;
		}
		return super.mobInteract(player, hand);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16) {
			this.empezarAccion(ALZAR_PINZAS, 110);
		} else if (dado < 36) {
			this.empezarAccion(MIRAR_OJOS, 100);
		} else if (dado < 52) {
			this.empezarAccion(LIMPIAR_PINZA, 110);
		} else if (dado < 68) {
			this.empezarAccion(PATALEAR, 100);
		} else if (dado < 84) {
			this.empezarAccion(ASOMARSE, 110);
		} else {
			this.empezarAccion(SALUDAR, 110);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 68 ? 1 : dado < 88 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 1.0; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tickCount % 10 == 0) {
			for (LivingEntity e : Util.cerca(this, LivingEntity.class, 3)) {
				if (e instanceof Player p && !p.isShiftKeyDown() && !p.isSpectator() && !p.getMainHandItem().is(Items.NAUTILUS_SHELL) && !this.isFood(p.getMainHandItem())
						|| e instanceof AnimalBase a && a.caracter() == Caracter.AGRESIVO && !a.isTame()) {
					this.esconderse(50);
					break;
				}
			}
		}
		if (this.tickCount % 160 == 0 && this.escondido <= 0 && this.mudanza <= 0 && this.random.nextInt(4) == 0) {   // cambio de casa entre vecinos
			for (CangrejoErmitano o : Util.cerca(this, CangrejoErmitano.class, 2)) {
				if (o.escondido <= 0 && o.mudanza <= 0 && o.variante() != this.variante() && !o.isBaby() && !this.isBaby()) {
					int mia = this.variante();
					this.mudarse(o.variante());
					o.mudarse(mia);
					break;
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.KELP) || s.is(Items.SEAGRASS);
	}
}
