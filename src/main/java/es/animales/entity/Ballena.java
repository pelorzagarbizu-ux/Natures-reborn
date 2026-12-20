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
 * Ballena jorobada: un gigante tranquilo. Canta canciones larguísimas, resopla al subir a respirar
 * y a veces salta entera fuera del agua.
 */
@SuppressWarnings("unused")
public class Ballena extends AnimalBase {
	public Ballena(final EntityType<? extends Ballena> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_SALTO = 0, ESP_CANTAR = 1;
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.3F, 0.05F);
	private int salto;

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 120.0).add(Attributes.MOVEMENT_SPEED, 0.7).add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_CANTAR, 100, 600, m -> m.isInWater(), m -> {
			if (m.tickCount % 25 == 0) m.playSound(SoundEvents.NOTE_BLOCK_FLUTE.value(), 3.0F, 0.5F + m.getRandom().nextFloat() * 0.3F);
		}));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, 2, 60, 1200, m -> m.isInWater(), m -> {
			if (m.tickCount % 60 == 40 && m.level() instanceof ServerLevel sl) {
				Vec3 d = m.getLookAngle().scale(-3);
				sl.sendParticles(ParticleTypes.SPLASH, m.getX() + d.x, m.getY() + 1.5, m.getZ() + d.z, 80, 1.5, 0.4, 1.5, 0.3);
				m.playSound(SoundEvents.GENERIC_SPLASH, 3.0F, 0.5F);
			}
		}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.0 : this.variante() == 2 ? 0.9 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.salto > 0) {
			this.salto--;
			if (this.salto == 1 && this.isInWater()) {
				level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 1, this.getZ(), 120, 3.0, 0.4, 3.0, 0.3);
				this.playSound(SoundEvents.GENERIC_SPLASH, 3.0F, 0.4F);
			}
		} else if (this.isInWater() && this.random.nextInt(2400) == 0 && level.getBlockState(this.blockPosition().above(5)).isAir()) {
			this.setDeltaMovement(this.getLookAngle().x * 0.4, 1.3, this.getLookAngle().z * 0.4);
			this.salto = 50;
			this.animacionEspecial(ESP_SALTO);
		}
		if (this.tickCount % 160 == 0 && this.isInWater() && level.getBlockState(this.blockPosition().above(2)).isAir()) {   // soplo
			level.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 2.5, this.getZ(), 20, 0.2, 1.0, 0.2, 0.05);
			this.playSound(SoundEvents.PLAYER_SPLASH, 1.5F, 0.5F);
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int PLANEAR = 1, ALETA_AL_AGUA = 2, GIRAR_LENTO = 3, ESTIRARSE = 4, CABECEO = 5, ABRIR_BOCA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(PLANEAR, 170);
		} else if (dado >= 22 && dado < 36 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(ALETA_AL_AGUA, 120);
		} else if (dado >= 36 && dado < 52 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(GIRAR_LENTO, 160);
		} else if (dado >= 52 && dado < 66 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(ESTIRARSE, 130);
		} else if (dado >= 66 && dado < 84 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(CABECEO, 110);
		} else if (dado >= 84 && dado < 98 && this.isInWater() && this.getTarget() == null) {
			this.empezarAccion(ABRIR_BOCA, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 70 ? 1 : dado < 96 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return false;
	}
}
