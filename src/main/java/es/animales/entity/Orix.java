package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Órix: dos espadas de un metro en la frente. Vive en pleno desierto sin apenas beber y hasta los leones se lo piensan.
 */
public class Orix extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, null, 0.7F, 0.12F);
	public static final int ESGRIMA = 1, VIGILAR = 2, RUMIAR = 3, SACUDIRSE = 4, RASCARSE = 5, ESTIRARSE = 6;

	public Orix(final EntityType<? extends Orix> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 28.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ATTACK_DAMAGE, 6.0).add(Attributes.ATTACK_KNOCKBACK, 0.6).add(Attributes.KNOCKBACK_RESISTANCE, 0.2);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	/** En guardia: baja la frente y apunta a quien le amenaza. */
	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.getTarget() != null && this.distanceTo(this.getTarget()) < 9 ? 1.0F : 0.0F;
	}

	/** Quien le muerde de cerca se pincha con los cuernos. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && !this.isBaby() && this.isAlive() && source.getDirectEntity() instanceof LivingEntity e && e != this && !(e instanceof Orix)
				&& this.distanceTo(e) < 3.5F && this.random.nextInt(2) == 0) {
			level.broadcastEntityEvent(this, EVENTO_ATAQUE);
			e.hurtServer(level, this.damageSources().thorns(this), 3.0F);
			Vec3 d = e.position().subtract(this.position()).multiply(1, 0, 1).normalize();
			e.push(d.x * 0.4, 0.1, d.z * 0.4);
		}
		return golpe;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(ESGRIMA, 80);
		} else if (dado < 44) {
			this.empezarAccion(VIGILAR, 100);
		} else if (dado < 64) {
			this.empezarAccion(RUMIAR, 200);
		} else if (dado < 78) {
			this.empezarAccion(SACUDIRSE, 80);
		} else if (dado < 88) {
			this.empezarAccion(RASCARSE, 90);
		} else {
			this.empezarAccion(ESTIRARSE, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ESGRIMA && pasados > 10 && pasados % 14 == 0) {
			this.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 0.25F, 0.7F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.97; case 2 -> 1.0; case 3 -> 1.08; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.CACTUS) || s.is(Items.DRIED_KELP);
	}
}
