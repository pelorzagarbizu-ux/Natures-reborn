package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

/**
 * Tarántula: si la molestas se frota la barriga y te llena de pelos que pican. Y cada cierto tiempo muda la piel y crece.
 */
public class Tarantula extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SPIDER_HURT, SoundEvents.SPIDER_DEATH, null, 1.6F, 0.05F);
	public static final int PATAS_ARRIBA = 1, LAMERSE_PATA = 2, REBOTAR = 3, FROTAR_PALPOS = 4, ENCOGERSE = 5, DESCANSAR = 6;
	public static final int ESP_PELOS = 0, ESP_MUDA = 1;
	private int muda = 9000, mudas, saciado = 600, pelos;

	public Tarantula(final EntityType<? extends Tarantula> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.FOLLOW_RANGE, 12.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** Para las pruebas: le toca mudar ya. */
	public void aMudar() { this.muda = 0; }

	public int mudas() { return this.mudas; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 20, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && (e instanceof GrilloCueva || e instanceof RanaCueva || e instanceof HormigaCortahojas || e.getType() == EntityTypes.SILVERFISH)));
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 50, 0), this);
		if (!objetivo.isAlive()) {
			this.saciado = 4000 + this.random.nextInt(4000);
		}
	}

	/** Una nube de pelillos: pican en los ojos y quitan las ganas de seguir. */
	public void lanzarPelos(final LivingEntity a) {
		this.pelos = 200;
		this.terminarAccion();
		this.animacionEspecial(ESP_PELOS);
		this.llamar("grito", 0.8F);
		a.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0), this);
		a.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 0), this);
		if (this.level() instanceof ServerLevel sl) {
			Vec3 d = a.position().subtract(this.position()).scale(0.5);
			sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COARSE_DIRT.defaultBlockState()), this.getX() + d.x, this.getY() + 0.5, this.getZ() + d.z, 24, 0.4, 0.3, 0.4, 0.05);
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive() && this.pelos <= 0 && source.getEntity() instanceof LivingEntity a && this.distanceToSqr(a) < 20) {
			this.lanzarPelos(a);
		}
		return golpe;
	}

	@Override
	protected void guardarPropio(final ValueOutput out) {
		out.putInt("muda", this.muda);
		out.putInt("mudas", this.mudas);
	}

	@Override
	protected void leerPropio(final ValueInput in) {
		this.muda = in.getIntOr("muda", 9000);
		this.mudas = in.getIntOr("mudas", 0);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(PATAS_ARRIBA, 100);
		} else if (dado < 38) {
			this.empezarAccion(LAMERSE_PATA, 110);
		} else if (dado < 52) {
			this.empezarAccion(REBOTAR, 100);
		} else if (dado < 72) {
			this.empezarAccion(FROTAR_PALPOS, 100);
		} else if (dado < 86) {
			this.empezarAccion(ENCOGERSE, 120);
		} else {
			this.empezarAccion(DESCANSAR, 140);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.9; case 2 -> 1.1; case 3 -> 0.95; default -> 1.0; } * (1.0 + 0.08 * this.mudas);
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.pelos > 0) {
			this.pelos--;
		}
		if (this.muda > 0) {
			this.muda--;
		} else if (this.muda == 0 && this.onGround() && this.getTarget() == null && this.hurtTime == 0) {
			this.terminarAccion();
			this.animacionEspecial(ESP_MUDA);
			this.muda = -1;
		} else if (this.muda < 0) {   // quieta mientras sale de la piel vieja
			this.getNavigation().stop();
			if (--this.muda == -90) {
				this.playSound(SoundEvents.TURTLE_EGG_CRACK, 0.8F, 0.7F);
				level.sendParticles(ParticleTypes.POOF, this.getX(), this.getY() + 0.3, this.getZ(), 8, 0.3, 0.1, 0.3, 0.01);
				this.spawnAtLocation(level, new ItemStack(Items.STRING, 1 + this.random.nextInt(2)));
				this.heal(this.getMaxHealth());
				this.mudas = Math.min(3, this.mudas + 1);
			} else if (this.muda <= -120) {
				this.muda = 24000 + this.random.nextInt(24000);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
