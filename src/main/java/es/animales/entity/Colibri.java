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
 * Colibrí: diminuto y rapidísimo. Se queda quieto en el aire delante de las flores para beber néctar
 * y, al polinizarlas, hace que broten flores nuevas alrededor.
 */
@SuppressWarnings("unused")
public class Colibri extends AnimalBase {
	public Colibri(final EntityType<? extends Colibri> type, final Level level) {
		super(type, level);
	}


	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 2.0F, 0.2F);
	private BlockPos flor;

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 4.0).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.SAFE_FALL_DISTANCE, 200.0).add(Attributes.FLYING_SPEED, 0.8);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.0 : this.variante() == 2 ? 1.1 : this.variante() == 3 ? 0.7 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tickCount % 3 == 0) this.playSound(SoundEvents.ELYTRA_FLYING, 0.03F, 3.0F);
		if (this.flor == null && this.tickCount % 60 == 0) {
			for (BlockPos p : BlockPos.betweenClosed(this.blockPosition().offset(-6, -3, -6), this.blockPosition().offset(6, 3, 6))) {
				if (level.getBlockState(p).is(BlockTags.SMALL_FLOWERS) && this.random.nextInt(4) == 0) { this.flor = p.immutable(); break; }
			}
		}
		if (this.flor != null) {
			BlockState f = level.getBlockState(this.flor);
			if (!f.is(BlockTags.SMALL_FLOWERS)) { this.flor = null; return; }
			Vec3 ante = Vec3.atCenterOf(this.flor).add(0, 0.6, 0);
			this.getMoveControl().setWantedPosition(ante.x, ante.y, ante.z, 0.6);
			if (this.distanceToSqr(ante) < 1.0 && this.tickCount % 40 == 0) {
				level.sendParticles(ParticleTypes.HAPPY_VILLAGER, ante.x, ante.y, ante.z, 3, 0.3, 0.2, 0.3, 0);
				if (this.random.nextInt(5) == 0) {   // poliniza: brota otra flor igual cerca
					BlockPos n = this.flor.offset(this.random.nextInt(5) - 2, 0, this.random.nextInt(5) - 2);
					if (level.getBlockState(n).isAir() && level.getBlockState(n.below()).is(BlockTags.DIRT)) {
						level.setBlockAndUpdate(n, f);
					}
				}
				if (this.random.nextInt(4) == 0) this.flor = null;
			}
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() ? 1.0F : 0.0F;
	}


	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int MIRAR_RAPIDO = 1, ALISARSE = 2, SACUDIR_PLUMAS = 3, ESTIRAR_ALA = 4, LIMPIAR_PICO = 5, RASCARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(MIRAR_RAPIDO, 70);
		} else if (dado >= 22 && dado < 40 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado >= 40 && dado < 54 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(SACUDIR_PLUMAS, 60);
		} else if (dado >= 54 && dado < 68 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRAR_ALA, 90);
		} else if (dado >= 68 && dado < 82 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(LIMPIAR_PICO, 90);
		} else if (dado >= 82 && dado < 92 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 68 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.POPPY) || s.is(Items.DANDELION) || s.is(Items.CORNFLOWER) || s.is(Items.ALLIUM);
	}
}
