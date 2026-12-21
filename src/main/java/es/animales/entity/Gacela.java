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
 * Gacela de Thomson: rapidísima y asustadiza. Cuando huye da brincos altísimos con las cuatro patas tiesas
 * para que el depredador vea lo en forma que está.
 */
@SuppressWarnings("unused")
public class Gacela extends AnimalBase {
	public Gacela(final EntityType<? extends Gacela> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_PASTAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH, SoundEvents.GOAT_STEP, 1.6F, 0.15F);
	private int brinco;

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.34);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 2.0; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Player.class, 9.0F, 1.4, 2.0, e -> e instanceof Player p && !p.isShiftKeyDown()));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PASTAR, 60, 300, m -> true, m -> {}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 2 ? 0.8 : this.variante() == 1 ? 1.12 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.brinco > 0) this.brinco--;
		// brinco (stotting) al huir
		if (this.brinco == 0 && this.onGround() && this.getDeltaMovement().horizontalDistanceSqr() > 0.04) {
			this.setDeltaMovement(this.getDeltaMovement().add(0, 0.55, 0));
			this.brinco = 14 + this.random.nextInt(10);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int SALTAR = 1, ALERTA = 2, TUMBARSE = 3, RASCARSE = 4, ESTIRARSE = 5, ESTIRAR_PATA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16) {
			this.empezarAccion(SALTAR, 50);
		} else if (dado >= 16 && dado < 38) {
			this.empezarAccion(ALERTA, 90);
		} else if (dado >= 38 && dado < 54) {
			this.empezarAccion(TUMBARSE, 240);
		} else if (dado >= 54 && dado < 69) {
			this.empezarAccion(RASCARSE, 80);
		} else if (dado >= 69 && dado < 84) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 84 && dado < 88) {
			this.empezarAccion(ESTIRAR_PATA, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == SALTAR) {
			if (pasados % 16 == 6) {
				this.playSound(SoundEvents.GOAT_LONG_JUMP, 0.6F, 1.4F);
			}
			if (pasados % 12 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 50 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 1.3F);
			}
		}
		if (accion == RASCARSE) {
			if (pasados % 60 == 6) {
				this.playSound(SoundEvents.GOAT_AMBIENT, 0.3F, 1.5F);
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
