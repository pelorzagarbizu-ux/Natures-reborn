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
 * Puma: el gran gato de las montañas. Acecha desde las rocas y salta muchísimo para caer sobre su presa.
 * Neutral con las personas.
 */
@SuppressWarnings("unused")
public class Puma extends AnimalBase {
	public Puma(final EntityType<? extends Puma> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_ACICALARSE = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH, null, 0.65F, 0.1F);
	private int salto;

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 26.0).add(Attributes.MOVEMENT_SPEED, 0.31).add(Attributes.ATTACK_DAMAGE, 6.0)
			.add(Attributes.JUMP_STRENGTH, 0.7).add(Attributes.SAFE_FALL_DISTANCE, 8.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double distanciaAtaque() { return 6.0; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Rabbit.class, 40, true, false, null));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ACICALARSE, 50, 700, m -> true, m -> {}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.05 : this.variante() == 2 ? 0.95 : this.variante() == 3 ? 1.0 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.salto > 0) this.salto--;
		LivingEntity t = this.getTarget();
		if (t != null && this.salto == 0 && this.onGround() && this.distanceToSqr(t) < 36 && this.distanceToSqr(t) > 4) {
			Vec3 d = t.position().subtract(this.position()).normalize();
			this.setDeltaMovement(d.x * 0.9, 0.6, d.z * 0.9);
			this.salto = 60;
			this.playSound(SoundEvents.OCELOT_HURT, 0.9F, 0.7F);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.salto > 45 ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ESCUCHAR = 1, OLFATEAR = 2, AFILAR_GARRAS = 3, ESTIRARSE = 4, BOSTEZAR = 5, TUMBARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESCUCHAR, 110);
		} else if (dado >= 26 && dado < 48 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 48 && dado < 64 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(AFILAR_GARRAS, 110);
		} else if (dado >= 64 && dado < 82 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(ESTIRARSE, 120);
		} else if (dado >= 82 && dado < 96 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(BOSTEZAR, 90);
		} else if (dado >= 96 && dado < 122 && this.onGround() && this.getTarget() == null && !this.isInWater()) {
			this.empezarAccion(TUMBARSE, 260);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR) {
			if (pasados % 22 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.3F, 1.6F);
			}
		}
		if (accion == AFILAR_GARRAS) {
			if (pasados % 50 == 6) {
				this.playSound(SoundEvents.GOAT_SCREAMING_AMBIENT, 0.1F, 1.5F);
			}
			if (pasados % 4 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.COARSE_DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == BOSTEZAR) {
			if (pasados % 30 == 6) {
				this.playSound(SoundEvents.OCELOT_AMBIENT, 0.2F, 0.7F);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 140 == 6) {
				this.playSound(SoundEvents.OCELOT_AMBIENT, 0.15F, 0.7F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.MUTTON);
	}
}
