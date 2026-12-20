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
 * Demonio de Tasmania: pequeño pero feroz. Chilla con la boca abierta de par en par y su mordisco
 * es de los más fuertes que existen. Se come hasta los huesos (y los busca por el suelo).
 */
@SuppressWarnings("unused")
public class DemonioTasmania extends AnimalBase {
	public DemonioTasmania(final EntityType<? extends DemonioTasmania> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_CHILLAR = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_SCREECH, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.6F, 0.2F);

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.28).add(Attributes.ATTACK_DAMAGE, 6.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_CHILLAR, 30, 600, m -> true, m -> {
			if (m.tickCount % 15 == 0) m.playSound(SoundEvents.FOX_SCREECH, 1.0F, 0.5F + m.getRandom().nextFloat() * 0.2F);
		}));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_CHILLAR);
		this.playSound(SoundEvents.FOX_SCREECH, 1.5F, 0.5F);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = 1.0F;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		// se come los huesos del suelo y se cura
		if (this.tickCount % 20 == 0) {
			for (ItemEntity it : Util.cerca(this, ItemEntity.class, 6)) {
				if (it.getItem().is(Items.BONE)) {
					if (this.distanceToSqr(it) < 2.5) {
						it.getItem().shrink(1);
						this.heal(4.0F);
						this.playSound(SoundEvents.FOX_EAT, 1.0F, 0.6F);
						level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, Items.BONE), this.getX(), this.getY() + 0.5, this.getZ(), 6, 0.2, 0.1, 0.2, 0.05);
					} else {
						this.getNavigation().moveTo(it, 1.2);
					}
					break;
				}
			}
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR = 1, GRUNIR = 2, ESCUCHAR = 3, RASCARSE = 4, ESTIRARSE = 5, TUMBARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 26 && dado < 44 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(GRUNIR, 80);
		} else if (dado >= 44 && dado < 64 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESCUCHAR, 90);
		} else if (dado >= 64 && dado < 78 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado >= 78 && dado < 90 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRARSE, 110);
		} else if (dado >= 90 && dado < 114 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(TUMBARSE, 260);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR) {
			if (pasados % 22 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.25F, 1.5F);
			}
		}
		if (accion == GRUNIR) {
			if (pasados % 16 == 6) {
				this.playSound(SoundEvents.FOX_AGGRO, 0.4F, 0.6F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BONE) || s.is(Items.ROTTEN_FLESH) || s.is(Items.CHICKEN);
	}
}
