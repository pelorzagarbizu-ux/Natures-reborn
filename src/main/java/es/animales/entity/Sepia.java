package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Sepia: cambia de color según el fondo, hipnotiza a su presa con destellos y, si la atacas, suelta tinta y se esfuma.
 */
public class Sepia extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SQUID_AMBIENT, SoundEvents.SQUID_HURT, SoundEvents.SQUID_DEATH, null, 1.4F, 0.0F);
	public static final int HIPNOTIZAR = 1, LUCIR_VOLANTE = 2, DISPARAR = 3, HACERSE_LA_ALGA = 4, MIRAR = 5;
	private int colorActual = 0xFFFFFF, tinta, saciado = 600;

	public Sepia(final EntityType<? extends Sepia> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.7).add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	private static final int[] DESTELLOS = {0xFF9A6A, 0xFFE27A, 0x8AF0C8, 0x8AB8FF, 0xE89AF0};

	private static int paso(final int a, final int b) { return a + (int) Math.signum(b - a) * Math.max(Math.min(1, Math.abs(b - a)), Math.abs(b - a) / 4); }

	/** Se acerca poco a poco al color que le toca: el del fondo, destellos si hipnotiza, o el suyo si está asustada. */
	private void colorear(final ServerLevel level) {
		int meta;
		if (this.accion() == HIPNOTIZAR) {
			meta = DESTELLOS[this.tickCount / 8 % DESTELLOS.length];
		} else if (this.tinta > 0) {
			meta = 0xFFFFFF;
		} else {
			int c = Util.colorSuelo(level, this.blockPosition().below());
			meta = 255 - (255 - (c >> 16 & 255)) * 6 / 10 << 16 | 255 - (255 - (c >> 8 & 255)) * 6 / 10 << 8 | 255 - (255 - (c & 255)) * 6 / 10;
		}
		this.colorActual = paso(this.colorActual >> 16 & 255, meta >> 16 & 255) << 16 | paso(this.colorActual >> 8 & 255, meta >> 8 & 255) << 8 | paso(this.colorActual & 255, meta & 255);
		this.ponerTinte(0xFF000000 | this.colorActual);
	}

	public boolean conTinta() { return this.tinta > 0; }

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.tinta == 0 && this.isAlive()) {
			this.tinta = 160;
			this.playSound(SoundEvents.SQUID_SQUIRT, 0.8F, 1.3F);
			level.sendParticles(ParticleTypes.SQUID_INK, this.getX(), this.getY() + 0.2, this.getZ(), 40, 0.4, 0.4, 0.4, 0.04);
			if (source.getEntity() instanceof LivingEntity a) {
				a.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 50, 0), this);
				this.setDeltaMovement(this.position().subtract(a.position()).normalize().scale(0.9));   // a chorro, hacia atrás
			}
		}
		return golpe;
	}

	/** Dispara los tentáculos a un pececito que se despiste. */
	private void pescar(final ServerLevel level) {
		for (Mob m : Util.cerca(this, Mob.class, 1.8)) {
			if (m.isAlive() && (m instanceof CangrejoErmitano || m instanceof AbstractFish && m.getBbWidth() < 0.6F)) {
				this.lookAt(m, 360F, 60F);
				level.broadcastEntityEvent(this, EVENTO_ATAQUE);
				m.hurtServer(level, this.damageSources().mobAttack(this), 6.0F);
				this.saciado = 1800 + this.random.nextInt(2400);
				this.heal(3.0F);
				return;
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(HIPNOTIZAR, 140);
		} else if (dado < 48) {
			this.empezarAccion(LUCIR_VOLANTE, 110);
		} else if (dado < 64) {
			this.empezarAccion(DISPARAR, 60);
		} else if (dado < 82) {
			this.empezarAccion(HACERSE_LA_ALGA, 144);
		} else {
			this.empezarAccion(MIRAR, 110);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.1; case 3 -> 0.65; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tinta > 0) {
			this.tinta--;
		}
		if (this.saciado > 0) {
			this.saciado--;
		} else if (this.tickCount % 10 == 0 && !this.isBaby() && this.isInWater()) {
			this.pescar(level);
		}
		if (this.tickCount % 3 == 0) {
			this.colorear(level);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.TROPICAL_FISH) || s.is(Items.COD);
	}
}
