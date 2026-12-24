package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Gavial: el cocodrilo de morro de pinza. Solo le interesan los peces: a ti ni te mira.
 */
public class Gavial extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.TURTLE_AMBIENT_LAND, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH, SoundEvents.TURTLE_SHAMBLE, 0.6F, 0.2F);
	public static final int BOCA_ABIERTA = 1, CHASQUEAR = 2, OLISQUEAR = 3, MENEAR_COLA = 4, OTEAR = 5, ZUMBAR = 6;
	public static final int ESP_TIJERETAZO = 0;
	private int saciado = 400;

	public Gavial(final EntityType<? extends Gavial> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 32.0).add(Attributes.MOVEMENT_SPEED, 0.18).add(Attributes.ATTACK_DAMAGE, 6.0).add(Attributes.ARMOR, 4.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override protected double velocidadAtaque() { return this.isInWater() ? 1.9 : 1.1; }

	private static boolean pez(final LivingEntity e) {
		return e instanceof AbstractFish || e instanceof AnimalBase a && a.acuatico() && a.getBbWidth() < 0.8F;
	}

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 30, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && this.isInWater() && e.isInWater() && pez(e)));
	}

	/** Para las pruebas: con hambre. */
	public void hambriento() { this.saciado = 0; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (pez(objetivo)) {
			this.animacionEspecial(ESP_TIJERETAZO);
			this.playSound(SoundEvents.PLAYER_SPLASH, 0.7F, 0.8F);
		}
		if (!objetivo.isAlive()) {
			this.saciado = 1200 + this.random.nextInt(2400);
			this.heal(4.0F);
		}
	}

	/** 1: flotando, solo asoman los ojos. 2: a por ello. */
	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() < 0.001 || i == 2 && this.getTarget() != null ? 1.0F : 0.0F;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(BOCA_ABIERTA, 180);
		} else if (dado < 42) {
			this.empezarAccion(CHASQUEAR, 50);
		} else if (dado < 60) {
			this.empezarAccion(OLISQUEAR, 120);
		} else if (dado < 74) {
			this.empezarAccion(MENEAR_COLA, 90);
		} else if (dado < 86) {
			this.empezarAccion(OTEAR, 100);
		} else {
			this.empezarAccion(ZUMBAR, 72);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ZUMBAR && pasados == 12) {
			this.llamar("bajo", 0.9F);
		}
		if (accion == ZUMBAR && pasados % 6 == 0 && this.isInWater()) {
			Vec3 d = Vec3.directionFromRotation(0, this.yBodyRot).scale(1.4);
			level.sendParticles(ParticleTypes.BUBBLE_POP, this.getX() + d.x, this.getY() + 0.6, this.getZ() + d.z, 4, 0.15, 0.05, 0.15, 0.02);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 74 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
