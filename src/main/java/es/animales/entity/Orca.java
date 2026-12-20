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
 * Orca: la reina del océano. Caza en grupo peces, focas y pingüinos; si una foca está en el borde
 * del hielo, provoca una ola para tirarla al agua. Con las personas es pacífica salvo que la ataquen.
 */
@SuppressWarnings("unused")
public class Orca extends AnimalBase {
	public Orca(final EntityType<? extends Orca> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_SALTO = 0, ESP_ESPIAR = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.5F, 0.1F);
	private int salto;

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 60.0).add(Attributes.MOVEMENT_SPEED, 1.2).add(Attributes.ATTACK_DAMAGE, 8.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }
	@Override protected boolean defiendeEnGrupo() { return true; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Foca.class, 30, false, false, null));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Pinguino.class, 40, false, false, null));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, AbstractFish.class, 60, false, false, null));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ESPIAR, 60, 900, m -> m.isInWater(), m -> {}));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, 2, 30, 700, m -> m.isInWater(), m -> {
			if (m.tickCount % 30 == 15 && m.level() instanceof ServerLevel sl) {
				sl.sendParticles(ParticleTypes.SPLASH, m.getX(), m.getY() + 1, m.getZ(), 40, 1.0, 0.3, 1.0, 0.2);
				m.playSound(SoundEvents.GENERIC_SPLASH, 1.5F, 0.7F);
			}
		}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.0 : this.variante() == 2 ? 1.05 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		LivingEntity t = this.getTarget();
		// ola: si la presa está fuera del agua y cerca de la orilla, la empuja al agua
		if (t != null && !t.isInWater() && this.isInWater() && this.distanceToSqr(t) < 25 && this.tickCount % 40 == 0) {
			Vec3 d = this.position().subtract(t.position()).normalize().scale(0.8);
			t.push(d.x, 0.3, d.z);
			level.sendParticles(ParticleTypes.SPLASH, t.getX(), t.getY(), t.getZ(), 30, 1.0, 0.3, 1.0, 0.2);
			this.playSound(SoundEvents.GENERIC_SPLASH, 1.5F, 0.6F);
		}
		if (this.salto > 0) {
			this.salto--;
		} else if (t == null && this.isInWater() && this.random.nextInt(1200) == 0 && level.getBlockState(this.blockPosition().above(3)).isAir()) {
			this.setDeltaMovement(this.getLookAngle().x * 0.6, 1.0, this.getLookAngle().z * 0.6);
			this.salto = 40;
			this.animacionEspecial(ESP_SALTO);
		}
		if (this.tickCount % 200 == 0 && this.isInWater() && level.getBlockState(this.blockPosition().above()).isAir()) {   // resopla
			level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 1.4, this.getZ(), 5, 0.1, 0.3, 0.1, 0.02);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.getTarget() != null ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int PLANEAR = 1, BARRIDO = 2, ECOLOCALIZAR = 3, GOLPEAR_AGUA = 4, BALANCEO = 5, ESTIRARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(PLANEAR, 160);
		} else if (dado >= 22 && dado < 42 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(BARRIDO, 120);
		} else if (dado >= 42 && dado < 60 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(ECOLOCALIZAR, 100);
		} else if (dado >= 60 && dado < 74 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(GOLPEAR_AGUA, 90);
		} else if (dado >= 74 && dado < 90 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(BALANCEO, 140);
		} else if (dado >= 90 && dado < 102 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(ESTIRARSE, 110);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return false;
	}
}
