package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WallClimberNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Caracol gigante: sin prisa. Deja rastro, sube por las paredes y se mete en la concha si lo asustas.
 */
public class CaracolGigante extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SLIME_HURT_SMALL, SoundEvents.SLIME_DEATH_SMALL, null, 1.3F, 0.0F);
	public static final int OTEAR = 1, RASPAR = 2, RECOGER_CUERNOS = 3, ASOMARSE = 4, RECOLOCAR_CONCHA = 5, SIESTA = 6;
	private int escondido, proximaBaba = 6000;

	public CaracolGigante(final EntityType<? extends CaracolGigante> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.09).add(Attributes.ARMOR, 4.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.3);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.0; }
	@Override protected PathNavigation createNavigation(final Level level) { return new WallClimberNavigation(this, level); }

	public boolean escondido() { return this.escondido > 0; }

	@Override
	public boolean isImmobile() { return super.isImmobile() || this.escondido > 0; }

	/** Pegado a la pared: sube despacito. */
	@Override
	public boolean onClimbable() { return this.horizontalCollision && this.escondido <= 0 || super.onClimbable(); }

	/** 1: metido en la concha. 2: trepando. */
	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.escondido > 0 || i == 2 && this.onClimbable() && !this.onGround() && !this.isInWater() ? 1.0F : 0.0F;
	}

	public void esconderse(final int ticks) {
		if (this.escondido <= 0) {
			this.playSound(SoundEvents.SLIME_SQUISH_SMALL, 0.4F, 0.7F);
			this.terminarAccion();
		}
		this.escondido = Math.max(this.escondido, ticks);
		this.getNavigation().stop();
	}

	/** Aquí y no en la IA, que escondido la tiene parada. */
	@Override
	public void tick() {
		super.tick();
		if (!(this.level() instanceof ServerLevel sl)) {
			return;
		}
		if (this.escondido > 0) {
			this.escondido--;
		} else if (this.tickCount % 6 == 0 && this.getDeltaMovement().lengthSqr() > 2.0E-4) {   // el rastro
			Vec3 d = Vec3.directionFromRotation(0, this.yBodyRot).scale(-this.getBbWidth() * 0.6);
			sl.sendParticles(ParticleTypes.ITEM_SLIME, this.getX() + d.x, this.getY() + 0.03, this.getZ() + d.z, 1, 0.08, 0, 0.08, 0);
		}
	}

	/** Dentro de la concha casi no le entran los golpes. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, this.escondido > 0 ? damage * 0.2F : damage);
		if (golpe && this.isAlive()) {
			this.esconderse(140);
		}
		return golpe;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(OTEAR, 120);
		} else if (dado < 46) {
			this.empezarAccion(RASPAR, 112);
		} else if (dado < 64) {
			this.empezarAccion(RECOGER_CUERNOS, 90);
		} else if (dado < 76) {
			this.empezarAccion(ASOMARSE, 130);
		} else if (dado < 88) {
			this.empezarAccion(RECOLOCAR_CONCHA, 100);
		} else {
			this.empezarAccion(SIESTA, 200);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == RASPAR && pasados % 28 == 14) {
			this.playSound(SoundEvents.HONEY_BLOCK_SLIDE, 0.15F, 1.7F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.9; case 3 -> 1.1; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		AttributeInstance paso = this.getAttribute(Attributes.MOVEMENT_SPEED);
		double v = this.isInWaterOrRain() ? 0.13 : 0.09;   // con lluvia se anima
		if (paso != null && paso.getBaseValue() != v) {
			paso.setBaseValue(v);
		}
		if (this.tickCount % 10 == 0 && this.onGround()) {
			for (Player p : Util.cerca(this, Player.class, 2.5)) {
				if (p.isSprinting() && !p.isSpectator()) {
					this.esconderse(80);
				}
			}
		}
		if (!this.isBaby() && --this.proximaBaba <= 0) {
			this.proximaBaba = 6000 + this.random.nextInt(6000);
			this.spawnAtLocation(level, new ItemStack(Items.SLIME_BALL));
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES) || s.is(Items.CARROT) || s.is(Items.BROWN_MUSHROOM);
	}
}
