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
import net.minecraft.world.entity.EntitySpawnReason;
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
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.AbstractSchoolingFish;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.tags.BiomeTags;
import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;

/**
 * Cobra real: si te acercas demasiado se alza, abre la capucha y bufa. Si no te apartas, muerde con veneno.
 */
@SuppressWarnings("unused")
public class Cobra extends AnimalBase {
	public Cobra(final EntityType<? extends Cobra> type, final Level level) {
		super(type, level);
	}


	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SILVERFISH_HURT, SoundEvents.SILVERFISH_DEATH, null, 0.7F, 0.1F);
	private int alzada;

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.25).add(Attributes.ATTACK_DAMAGE, 3.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 0.85 : this.variante() == 2 ? 0.8 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.alzada > 0) this.alzada--;
		if (this.tickCount % 10 == 0) {
			for (Player p : Util.cerca(this, Player.class, 5)) {
				if (p.isCreative() || p.isSpectator()) continue;
				if (this.alzada <= 0) this.playSound(SoundEvents.LLAMA_SPIT, 1.0F, 0.5F);   // bufido
				this.alzada = 60;
				this.getLookControl().setLookAt(p);
				// si sigue acercándose, ataca
				if (this.distanceToSqr(p) < 4 && !p.isShiftKeyDown() && level.getDifficulty() != Difficulty.PEACEFUL) this.setTarget(p);
			}
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.addEffect(new MobEffectInstance(MobEffects.POISON, 140, 1), this);
	}

	@Override
	public boolean isImmobile() {
		return (this.alzada > 0 && this.getTarget() == null) || super.isImmobile();
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && (this.alzada > 0 || this.getTarget() != null) ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ALZARSE = 1, BAILE = 2, OTEAR = 3, BOSTEZAR = 4, ONDULAR = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ALZARSE, 150);
		} else if (dado >= 20 && dado < 34 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(BAILE, 170);
		} else if (dado >= 34 && dado < 56 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado >= 56 && dado < 68 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(BOSTEZAR, 60);
		} else if (dado >= 68 && dado < 86 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ONDULAR, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 68 ? 1 : dado < 88 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
