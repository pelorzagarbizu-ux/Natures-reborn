package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Cangrejo herradura: si una ola o un golpe lo ponen patas arriba, clava la cola, hace palanca y se da la vuelta.
 */
public class CangrejoHerradura extends FondoBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 0.5F, 0.0F);
	public static final int BLANDIR_COLA = 1, ENTERRARSE = 2, ESCARBAR = 3, LEVANTARSE = 4, PEONZA = 5;
	public static final int ESP_ENDEREZARSE = 0;
	private int volcado;

	public CangrejoHerradura(final EntityType<? extends CangrejoHerradura> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.14).add(Attributes.ARMOR, 14.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.3; }

	/** Patas arriba o dándose la vuelta. */
	public boolean volcado() { return this.volcado > 0; }

	/** Patas arriba un rato; los últimos 44 ticks son para enderezarse. */
	public void volcar(final int ticks) {
		this.terminarAccion();
		this.getNavigation().stop();
		this.volcado = Math.max(45, ticks);
	}

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.volcado > 32 ? 1.0F : 0.0F; }

	@Override public boolean isImmobile() { return super.isImmobile() || this.volcado(); }

	/** Va aquí y no en la cabeza del bicho porque, patas arriba, la cabeza no manda. */
	@Override
	public void tick() {
		super.tick();
		if (this.level() instanceof ServerLevel && this.volcado > 0 && --this.volcado == 44) {
			this.animacionEspecial(ESP_ENDEREZARSE);
			this.playSound(SoundEvents.SAND_BREAK, 0.5F, 0.8F);
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive() && !this.volcado() && source.getEntity() != null && this.random.nextInt(3) == 0) {
			this.volcar(90 + this.random.nextInt(80));
		}
		return golpe;
	}

	/** Si lo ves patas arriba, échale una mano. */
	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		if (this.volcado > 45) {
			if (this.level() instanceof ServerLevel level) {
				this.volcado = 45;
				level.sendParticles(ParticleTypes.HEART, this.getX(), this.getY() + 0.6, this.getZ(), 4, 0.3, 0.2, 0.3, 0);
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
		if (dado < 22) {
			this.empezarAccion(BLANDIR_COLA, 100);
		} else if (dado < 42) {
			this.empezarAccion(ENTERRARSE, 150);
		} else if (dado < 70) {
			this.empezarAccion(ESCARBAR, 100);
		} else if (dado < 86) {
			this.empezarAccion(LEVANTARSE, 90);
		} else {
			this.empezarAccion(PEONZA, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ENTERRARSE && (pasados < 30 || pasados > 128) && pasados % 6 == 0) {
				BlockState suelo = level.getBlockState(this.blockPosition().below());
				if (!suelo.isAir()) {
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.0, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.0, 8, 0.2, 0.05, 0.2, 0.05);
				}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 0.9; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.onGround() && this.accion() == 0 && this.random.nextInt(3600) == 0) {   // una ola traicionera
			this.volcar(100 + this.random.nextInt(100));
			this.setDeltaMovement(this.getDeltaMovement().add(0, 0.25, 0));
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.KELP) || s.is(ModItems.GRILLO);
	}
}
