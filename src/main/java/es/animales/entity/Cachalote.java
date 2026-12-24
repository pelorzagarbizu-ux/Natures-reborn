package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Cachalote: caza calamares gigantes a oscuras y duerme de pie, en grupo, como un bosque de torres.
 */
public class Cachalote extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.3F, 0.05F);
	public static final int PLANEAR = 1, CHASQUIDOS = 2, COLA_EN_ALTO = 3, ESTIRARSE = 4, MECERSE = 5, CHASCAR_MANDIBULA = 6;
	private int dormido, saciado = 1200, espera = 600;

	public Cachalote(final EntityType<? extends Cachalote> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 140.0).add(Attributes.MOVEMENT_SPEED, 0.75).add(Attributes.ATTACK_DAMAGE, 14.0).add(Attributes.FOLLOW_RANGE, 32.0).add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected double velocidadAtaque() { return 1.7; }

	public boolean dormido() { return this.dormido > 0; }

	/** Para las pruebas: con el estómago vacío. */
	public void hambriento() { this.saciado = 0; }

	/** A la cama: se pone de pie en el agua y ahí se queda. */
	public void dormir(final int ticks) {
		this.dormido = ticks;
		this.terminarAccion();
		this.getNavigation().stop();
	}

	/** Le hace falta sitio por arriba y por abajo, que duerme en vertical. */
	private boolean cabeDePie() {
		return this.isInWater() && this.level().getFluidState(this.blockPosition().above(5)).is(FluidTags.WATER) && this.level().getFluidState(this.blockPosition().below(2)).is(FluidTags.WATER);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new DormirGoal());
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 30, false, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && !this.dormido() && e.isInWater() && (e instanceof CalamarGigante || e.getType() == EntityTypes.SQUID)));
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		level.sendParticles(ParticleTypes.SQUID_INK, objetivo.getX(), objetivo.getY() + 0.5, objetivo.getZ(), 25, 0.6, 0.5, 0.6, 0.03);
		if (!objetivo.isAlive()) {
			this.saciado = 6000 + this.random.nextInt(6000);
			this.heal(20.0F);
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe) {
			this.dormido = 0;
		}
		return golpe;
	}

	/** Uno: a la caza, con la mandíbula suelta. Dos: dormido de pie. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.getTarget() != null || i == 2 && this.dormido() ? 1.0F : 0.0F; }

	private final class DormirGoal extends Goal {
		DormirGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override public boolean canUse() { return Cachalote.this.dormido() && Cachalote.this.getTarget() == null; }

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			Cachalote yo = Cachalote.this;
			yo.getNavigation().stop();
			yo.setXRot(0F);
			yo.setYya(0F);
			yo.setZza(0F);
			yo.setDeltaMovement(yo.getDeltaMovement().scale(0.9));
			if (yo.accion() != 0) {
				yo.terminarAccion();
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(PLANEAR, 170);
		} else if (dado < 44) {
			this.empezarAccion(CHASQUIDOS, 130);
		} else if (dado < 60) {
			this.empezarAccion(COLA_EN_ALTO, 120);
		} else if (dado < 74) {
			this.empezarAccion(ESTIRARSE, 130);
		} else if (dado < 86) {
			this.empezarAccion(MECERSE, 150);
		} else {
			this.empezarAccion(CHASCAR_MANDIBULA, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CHASQUIDOS && (pasados == 14 || pasados == 70)) {
			this.llamar("voz", 1.6F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 97 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.0; case 3 -> 1.05; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.dormido > 0) {
			this.dormido--;
		} else if (--this.espera <= 0) {
			this.espera = 200;
			// si uno del grupo ya duerme, los demás se apuntan enseguida
			boolean contagio = !level.getEntitiesOfClass(Cachalote.class, this.getBoundingBox().inflate(24), o -> o != this && o.dormido()).isEmpty();
			if (this.getTarget() == null && this.cabeDePie() && this.random.nextInt(contagio ? 2 : 12) == 0) {
				this.dormir(900 + this.random.nextInt(900));
				this.espera = 3600 + this.random.nextInt(3600);
			}
		}
		if (this.tickCount % 180 == 0 && !this.dormido() && this.isInWater() && level.getBlockState(this.blockPosition().above(3)).isAir()) {   // resopla
			level.sendParticles(ParticleTypes.CLOUD, this.getX() + this.getLookAngle().x * 2.5, this.getY() + 3.0, this.getZ() + this.getLookAngle().z * 2.5, 24, 0.2, 1.0, 0.2, 0.05);
			this.playSound(SoundEvents.PLAYER_SPLASH, 1.5F, 0.45F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return false;
	}
}
