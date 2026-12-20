package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.pathfinder.PathType;
import es.animales.port.ValueInput;
import es.animales.port.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.tags.BiomeTags;
import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;

/**
 * Puercoespín crestado: tranquilo, pero si te acercas eriza sus púas y las hace sonar.
 * Quien lo toque o lo golpee se pincha.
 */
@SuppressWarnings("unused")
public class Puercoespin extends AnimalBase {
	public Puercoespin(final EntityType<? extends Puercoespin> type, final Level level) {
		super(type, level);
	}


	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.ARMADILLO_AMBIENT, SoundEvents.ARMADILLO_HURT, SoundEvents.ARMADILLO_DEATH, null, 0.7F, 0.1F);
	private int erizado;

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	public void tick() {
		super.tick();
		if (this.level() instanceof ServerLevel sl) {
			if (this.erizado > 0) this.erizado--;
			if (this.tickCount % 5 == 0) {
				for (LivingEntity v : Util.cerca(this, LivingEntity.class, 3)) {
					if (v == this || v instanceof Puercoespin || (v instanceof Player p && (p.isShiftKeyDown() || p.isCreative()))) continue;
					if (this.erizado <= 0) this.playSound(SoundEvents.ARMADILLO_ROLL, 0.8F, 1.6F);
					this.erizado = 60;
					if (v.getBoundingBox().inflate(0.3).intersects(this.getBoundingBox())) {
						v.hurt(this.damageSources().thorns(this), 2.0F);
					}
				}
			}
		}
	}

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		if (source.getDirectEntity() instanceof LivingEntity atacante && atacante != this) {
			atacante.hurt(this.damageSources().thorns(this), 3.0F);   // se pincha
		}
		this.erizado = 100;
		return super.hurt(source, damage);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.erizado > 0 ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR = 1, ROER = 2, SACUDIR_PUAS = 3, RASCARSE = 4, ALERTA = 5, TUMBARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 26 && dado < 44 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ROER, 110);
		} else if (dado >= 44 && dado < 60 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(SACUDIR_PUAS, 70);
		} else if (dado >= 60 && dado < 74 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado >= 74 && dado < 96 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ALERTA, 120);
		} else if (dado >= 96 && dado < 120 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(TUMBARSE, 260);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR) {
			if (pasados % 22 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.25F, 1.3F);
			}
		}
		if (accion == ROER) {
			if (pasados % 8 == 6) {
				this.playSound(SoundEvents.FOX_EAT, 0.35F, 1.2F);
			}
		}
		if (accion == SACUDIR_PUAS) {
			if (pasados % 5 == 4) {
				this.playSound(SoundEvents.BAMBOO_HIT, 0.35F, 1.4F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 0.95 : this.variante() == 2 ? 1.1 : this.variante() == 3 ? 1.0 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.APPLE) || s.is(Items.CARROT) || s.is(Items.POTATO);
	}
}
