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
 * Ñu azul: vive en manadas enormes que se mueven todas juntas en la misma dirección (la gran migración).
 * Si uno se asusta, salen todos corriendo.
 */
@SuppressWarnings("unused")
public class Nu extends AnimalBase {
	public Nu(final EntityType<? extends Nu> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_PASTAR = 0, ESP_SACUDIR = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, SoundEvents.GOAT_STEP, 0.55F, 0.15F);

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.27);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PASTAR, 60, 300, m -> true, m -> {}));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_SACUDIR, 20, 500, m -> true, m -> {}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 2 ? 0.88 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		// migración: cada cierto tiempo sigue el rumbo medio de la manada
		if (this.tickCount % 60 == 0 && this.getNavigation().isDone()) {
			Vec3 rumbo = Vec3.ZERO;
			int n = 0;
			for (Nu o : Util.cerca(this, Nu.class, 12)) {
				if (o != this) { rumbo = rumbo.add(o.getDeltaMovement()); n++; }
			}
			if (n >= 2 && rumbo.horizontalDistanceSqr() > 1.0E-4) {
				Vec3 d = rumbo.normalize().scale(10);
				this.getNavigation().moveTo(this.getX() + d.x, this.getY(), this.getZ() + d.z, 1.0);
			} else if (n >= 2 && this.random.nextInt(8) == 0) {   // alguien arranca
				float ang = (this.tickCount / 2400) * 1.3F;
				this.getNavigation().moveTo(this.getX() + Math.cos(ang) * 14, this.getY(), this.getZ() + Math.sin(ang) * 14, 1.0);
			}
		}
		// si uno huye, huyen todos
		if (this.getLastHurtByMob() != null && this.tickCount % 10 == 0) {
			for (Nu o : Util.cerca(this, Nu.class, 10)) {
				if (o.getLastHurtByMob() == null) o.setLastHurtByMob(this.getLastHurtByMob());
			}
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.getDeltaMovement().horizontalDistanceSqr() > 0.03 ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int BRINCAR = 1, BEBER = 2, ARRODILLARSE = 3, REVOLCARSE = 4, ESTIRARSE = 5, SACUDIR_CABEZA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 15 && !this.isBaby()) {
			this.empezarAccion(BRINCAR, 60);
		} else if (dado >= 15 && dado < 32) {
			this.empezarAccion(BEBER, 120);
		} else if (dado >= 32 && dado < 47 && !this.isBaby()) {
			this.empezarAccion(ARRODILLARSE, 90);
		} else if (dado >= 47 && dado < 60) {
			this.empezarAccion(REVOLCARSE, 100);
		} else if (dado >= 60 && dado < 77) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 77 && dado < 94) {
			this.empezarAccion(SACUDIR_CABEZA, 50);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BRINCAR) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.GOAT_LONG_JUMP, 0.8F, 0.8F);
			}
			if (pasados % 8 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == BEBER) {
			if (pasados % 24 == 6) {
				this.playSound(SoundEvents.GENERIC_DRINK.value(), 0.5F, 0.8F);
			}
		}
		if (accion == ARRODILLARSE) {
			if (pasados % 30 == 6) {
				this.playSound(SoundEvents.GOAT_RAM_IMPACT, 0.6F, 1F);
			}
			if (pasados % 10 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == REVOLCARSE) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.GENERIC_SPLASH, 0.3F, 0.6F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
	}

	@Override public int variantes() { return 3; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(10); return dado < 5 ? 0 : dado < 8 ? 1 : 2; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT);
	}
}
