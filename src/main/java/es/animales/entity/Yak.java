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
 * Yak: gigante peludo de las montañas. Se domestica con trigo; domesticado se puede ordeñar, esquilar
 * (da lana de yak) y, con silla, montar.
 */
@SuppressWarnings("unused")
public class Yak extends AnimalBase {
	public Yak(final EntityType<? extends Yak> type, final Level level) {
		super(type, level);
	}


	public static final int ESP_PASTAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RAVAGER_AMBIENT, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH, SoundEvents.RAVAGER_STEP, 1.8F, 0.1F);
	private int lana = 0;
	private static final EntityDataAccessor<Boolean> DATA_COFRE = SynchedEntityData.defineId(Yak.class, EntityDataSerializers.BOOLEAN);
	private final net.minecraft.world.SimpleContainer carga = new net.minecraft.world.SimpleContainer(27);

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_COFRE, false);
	}

	public boolean tieneCofre() { return this.entityData.get(DATA_COFRE); }
	public net.minecraft.world.SimpleContainer carga() { return this.carga; }

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.ATTACK_DAMAGE, 5.0)
			.add(Attributes.STEP_HEIGHT, 1.1).add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.WHEAT); }
	@Override protected int dificultadDomesticar() { return 4; }
	@Override public int getAmbientSoundInterval() { return 320; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PASTAR, 60, 300, m -> !m.isVehicle(), m -> {}));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, 1, 24, 600, m -> true, m -> {
			if (m.tickCount % 6 == 0 && m.level() instanceof ServerLevel sl) {
				sl.sendParticles(ParticleTypes.SNOWFLAKE, m.getX(), m.getY() + 1.4, m.getZ(), 6, 0.6, 0.3, 0.6, 0.02);
			}
		}));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, 2, 30, 400, m -> true, m -> {
			if (m.tickCount % 30 == 10 && m.level() instanceof ServerLevel sl) {
				Vec3 d = m.getLookAngle();
				sl.sendParticles(ParticleTypes.CLOUD, m.getX() + d.x * 1.2, m.getY() + 1.0, m.getZ() + d.z * 1.2, 4, 0.1, 0.05, 0.1, 0.01);
				m.playSound(SoundEvents.RAVAGER_STEP, 0.4F, 1.6F);
			}
		}));
	}

	@Override
	public boolean canUseSlot(final EquipmentSlot slot) {
		return slot != EquipmentSlot.SADDLE ? super.canUseSlot(slot) : this.isAlive() && !this.isBaby() && this.isTame();
	}

	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (!this.isBaby() && stack.is(Items.BUCKET)) {   // ordeñar
			player.playSound(SoundEvents.COMPOSTER_FILL, 1.0F, 0.8F);
			stack.shrink(1);
			ItemStack leche = new ItemStack(Items.MILK_BUCKET);
			if (!player.getInventory().add(leche) && this.level() instanceof ServerLevel sl) this.spawnAtLocation(sl, leche);
			return InteractionResult.SUCCESS;
		}
		if (!this.isBaby() && stack.is(Items.SHEARS) && this.lana <= 0) {   // esquilar
			if (this.level() instanceof ServerLevel sl) {
				this.spawnAtLocation(sl, new ItemStack(ModItems.LANA_YAK, 1 + this.random.nextInt(3)));
				this.playSound(SoundEvents.SNOW_BREAK, 1.0F, 0.7F);
				this.lana = 6000;
			}
			return InteractionResult.SUCCESS;
		}
		if (this.isTame() && this.isOwnedBy(player) && !this.isBaby()) {
			if (!this.tieneCofre() && stack.is(Items.CHEST)) {   // le pone las alforjas
				if (!player.getAbilities().instabuild) stack.shrink(1);
				this.entityData.set(DATA_COFRE, true);
				this.playSound(SoundEvents.ARMOR_EQUIP_LEATHER.value(), 1.0F, 0.8F);
				return InteractionResult.SUCCESS;
			}
			if (this.tieneCofre() && player.isSecondaryUseActive()) {   // agachado: abre la carga
				if (!this.level().isClientSide()) {
					player.openMenu(new net.minecraft.world.SimpleMenuProvider(
						(id, inv, p) -> net.minecraft.world.inventory.ChestMenu.threeRows(id, inv, this.carga), this.getDisplayName()));
				}
				return InteractionResult.SUCCESS;
			}
			if (!this.isSaddled() && this.isEquippableInSlot(stack, EquipmentSlot.SADDLE)) {
				return stack.interactLivingEntity(player, this, hand);
			}
			if (this.isSaddled() && !this.isVehicle() && !player.isSecondaryUseActive() && !this.isFood(stack) && !this.comidaDomesticar(stack)) {
				if (!this.level().isClientSide()) {
					this.setOrderedToSit(false);
					player.startRiding(this);
				}
				return InteractionResult.SUCCESS;
			}
		}
		return super.mobInteract(player, hand);
	}

	@Override
	public void tick() {
		super.tick();
		if (this.lana > 0) this.lana--;
	}

	@Override
	public @org.jspecify.annotations.Nullable LivingEntity getControllingPassenger() {
		return this.isSaddled() && this.getFirstPassenger() instanceof Player p ? p : super.getControllingPassenger();
	}

	@Override
	protected void tickRidden(final Player controller, final Vec3 riddenInput) {
		super.tickRidden(controller, riddenInput);
		this.setRot(controller.getYRot(), controller.getXRot() * 0.5F);
		this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
	}

	@Override
	protected Vec3 getRiddenInput(final Player controller, final Vec3 selfInput) {
		return new Vec3(controller.xxa * 0.5F, 0.0, controller.zza <= 0.0F ? controller.zza * 0.25F : controller.zza);
	}

	@Override
	protected float getRiddenSpeed(final Player controller) {
		return (float) this.getAttributeValue(Attributes.MOVEMENT_SPEED) * 1.1F;
	}

	@Override
	public boolean isImmobile() {
		return this.isVehicle() ? false : super.isImmobile();
	}

	@Override
	protected void guardarPropio(final ValueOutput out) {
		out.putInt("lana", this.lana);
		out.putBoolean("cofre", this.tieneCofre());
		java.util.List<ItemStack> l = new java.util.ArrayList<>();
		for (int i = 0; i < this.carga.getContainerSize(); i++) l.add(this.carga.getItem(i));
		out.store("carga", ItemStack.OPTIONAL_CODEC.listOf(), l);
	}

	@Override
	protected void leerPropio(final ValueInput in) {
		this.lana = in.getIntOr("lana", 0);
		this.entityData.set(DATA_COFRE, in.getBooleanOr("cofre", false));
		in.read("carga", ItemStack.OPTIONAL_CODEC.listOf()).ifPresent(l -> {
			for (int i = 0; i < l.size() && i < this.carga.getContainerSize(); i++) this.carga.setItem(i, l.get(i));
		});
	}

	@Override
	public void die(final DamageSource fuente) {
		if (this.level() instanceof ServerLevel sl && this.tieneCofre()) {   // suelta la carga y el cofre
			for (int i = 0; i < this.carga.getContainerSize(); i++) {
				if (!this.carga.getItem(i).isEmpty()) this.spawnAtLocation(sl, this.carga.removeItemNoUpdate(i));
			}
			this.spawnAtLocation(sl, new ItemStack(Items.CHEST));
		}
		super.die(fuente);
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 2 ? (this.isVehicle() ? 1.0F : 0.0F) : i == 1 ? (this.tieneCofre() ? 1.0F : 0.0F) : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int RUMIAR = 1, REVOLCARSE = 2, GRUNIR = 3, HOZAR = 4, ESTIRARSE = 5, SACUDIR_CABEZA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20 && !this.isVehicle()) {
			this.empezarAccion(RUMIAR, 260);
		} else if (dado >= 20 && dado < 32 && !this.isVehicle() && !this.tieneCofre()) {
			this.empezarAccion(REVOLCARSE, 120);
		} else if (dado >= 32 && dado < 47 && !this.isVehicle()) {
			this.empezarAccion(GRUNIR, 50);
		} else if (dado >= 47 && dado < 62 && !this.isVehicle()) {
			this.empezarAccion(HOZAR, 110);
		} else if (dado >= 62 && dado < 77) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 77 && dado < 92) {
			this.empezarAccion(SACUDIR_CABEZA, 50);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == RUMIAR) {
			if (pasados % 45 == 6) {
				this.playSound(SoundEvents.HORSE_EAT, 0.5F, 0.5F);
			}
		}
		if (accion == REVOLCARSE) {
			if (pasados % 30 == 6) {
				this.playSound(SoundEvents.RAVAGER_STEP, 0.6F, 0.8F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == GRUNIR) {
			if (pasados % 22 == 6) {
				this.playSound(SoundEvents.RAVAGER_AMBIENT, 0.8F, 1.5F);
			}
		}
		if (accion == HOZAR) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.SNOW_BREAK, 0.7F, 0.8F);
			}
			if (pasados % 8 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { return this.random.nextInt(this.variantes()); }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.HAY_BLOCK);
	}
}
