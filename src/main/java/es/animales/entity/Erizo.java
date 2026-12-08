package es.animales.entity;

import es.animales.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

/** Erizo: pacífico y domesticable con bayas dulces. Si le atacan se hace bola y pincha. */
public class Erizo extends TamableAnimal {
	public static final int TICKS_BOLA = 60;
	public static final float DANO_PINCHAZO = 2.0F;

	private static final EntityDataAccessor<Boolean> DATA_BOLA =
		SynchedEntityData.defineId(Erizo.class, EntityDataSerializers.BOOLEAN);

	private int ticksBola;
	private int ticksHastaOlisquear = 100;

	public final AnimationState enrollarAnimationState = new AnimationState();
	public final AnimationState olisquearAnimationState = new AnimationState();

	public Erizo(final EntityType<? extends Erizo> type, final Level level) {
		super(type, level);
		this.setTame(false, false);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Animal.createAnimalAttributes()
			.add(Attributes.MAX_HEALTH, 8.0)
			.add(Attributes.MOVEMENT_SPEED, 0.2F);
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(1, new FloatGoal(this));
		this.goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
		this.goalSelector.addGoal(3, new TamableAnimal.TamableAnimalPanicGoal(1.4, DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES));
		this.goalSelector.addGoal(4, new BreedGoal(this, 1.0));
		this.goalSelector.addGoal(5, new TemptGoal(this, 1.1, this::isFood, false));
		this.goalSelector.addGoal(6, new FollowOwnerGoal(this, 1.1, 8.0F, 2.0F));
		this.goalSelector.addGoal(7, new FollowParentGoal(this, 1.1));
		this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 0.9));
		this.goalSelector.addGoal(9, new LookAtPlayerGoal(this, Player.class, 6.0F));
		this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
	}

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder entityData) {
		super.defineSynchedData(entityData);
		entityData.define(DATA_BOLA, false);
	}

	// ---- Bola ----

	public boolean estaHechoBola() {
		return this.entityData.get(DATA_BOLA);
	}

	public void hacerseBola() {
		this.hacerseBola(TICKS_BOLA);
	}

	public void hacerseBola(final int ticks) {
		if (!this.estaHechoBola()) {
			this.playSound(SoundEvents.ARMADILLO_ROLL, 0.8F, 1.3F);
		}
		this.entityData.set(DATA_BOLA, true);
		this.ticksBola = ticks;
		this.getNavigation().stop();
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.estaHechoBola();
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			this.enrollarAnimationState.animateWhen(this.estaHechoBola(), this.tickCount);
			if (!this.estaHechoBola() && this.walkAnimation.speed() < 0.05F && --this.ticksHastaOlisquear <= 0) {
				this.olisquearAnimationState.start(this.tickCount);
				this.ticksHastaOlisquear = 80 + this.random.nextInt(160);
			}
		} else if (this.ticksBola > 0 && --this.ticksBola == 0) {
			this.entityData.set(DATA_BOLA, false);
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		if (this.isInvulnerableTo(level, source)) {
			return false;
		}
		this.setOrderedToSit(false);
		Entity atacante = source.getEntity();
		boolean cuerpoACuerpo = atacante != null && atacante == source.getDirectEntity();
		if (atacante instanceof LivingEntity vivo && vivo != this) {
			boolean eraBola = this.estaHechoBola();
			this.hacerseBola();
			if (cuerpoACuerpo && !this.isOwnedBy(vivo)) {
				vivo.hurtServer(level, this.damageSources().thorns(this), DANO_PINCHAZO);
			}
			// Hecho bola, las púas le protegen: la mitad de daño.
			return super.hurtServer(level, source, eraBola ? damage * 0.5F : damage);
		}
		return super.hurtServer(level, source, damage);
	}

	@Override
	public float getAgeScale() {
		return this.isBaby() ? 0.5F : 1.0F;
	}

	// ---- Comida, domesticar y crías ----

	@Override
	public boolean isFood(final ItemStack itemStack) {
		return itemStack.is(Items.SWEET_BERRIES);
	}

	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (this.isTame()) {
			if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
				this.feed(player, hand, stack, 2.0F, 2.0F);
				return InteractionResult.SUCCESS;
			}
			InteractionResult result = super.mobInteract(player, hand);
			if (!result.consumesAction() && this.isOwnedBy(player)) {
				this.setOrderedToSit(!this.isOrderedToSit());
				this.jumping = false;
				this.navigation.stop();
				return InteractionResult.SUCCESS.withoutItem();
			}
			return result;
		}
		if (this.isFood(stack)) {
			if (!this.level().isClientSide()) {
				stack.consume(1, player);
				this.intentarDomesticar(player);
			}
			return InteractionResult.SUCCESS;
		}
		return super.mobInteract(player, hand);
	}

	/** Cada baya tiene 1 de 3 posibilidades de domesticarlo. */
	public void intentarDomesticar(final Player player) {
		if (this.random.nextInt(3) == 0) {
			this.tame(player);
			this.navigation.stop();
			this.setOrderedToSit(true);
			this.level().broadcastEntityEvent(this, (byte) 7);
		} else {
			this.level().broadcastEntityEvent(this, (byte) 6);
		}
	}

	@Override
	public @Nullable Erizo getBreedOffspring(final ServerLevel level, final AgeableMob partner) {
		Erizo cria = ModEntities.ERIZO.create(level, EntitySpawnReason.BREEDING);
		if (cria != null && this.isTame()) {
			cria.setOwnerReference(this.getOwnerReference());
			cria.setTame(true, true);
		}
		return cria;
	}

	@Override
	public boolean canMate(final Animal other) {
		return other instanceof Erizo otro && this.isTame() && otro.isTame() && super.canMate(other);
	}

	// ---- Sonidos (de momento, los del armadillo) ----

	@Override
	protected @Nullable SoundEvent getAmbientSound() {
		return this.estaHechoBola() ? null : SoundEvents.ARMADILLO_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(final DamageSource source) {
		return this.estaHechoBola() ? SoundEvents.ARMADILLO_HURT_REDUCED : SoundEvents.ARMADILLO_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.ARMADILLO_DEATH;
	}

	@Override
	public float getVoicePitch() {
		return super.getVoicePitch() * 1.4F;
	}

	@Override
	protected void playStepSound(final BlockPos pos, final BlockState blockState) {
		this.playSound(SoundEvents.ARMADILLO_STEP, 0.1F, 1.4F);
	}

	/** Comedero: domesticado y herido, busca uno con comida cerca. */
	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		if (this.isTame() && this.tickCount % 60 == 0 && this.getHealth() < this.getMaxHealth() && !this.isOrderedToSit()) {
			es.animales.block.Comedero.comerCerca(this, level);
		}
	}
}
