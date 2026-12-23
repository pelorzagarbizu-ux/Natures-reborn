package es.animales.entity;

import es.animales.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

/** Erizo: pacífico y domesticable con bayas dulces. Si le atacan se hace bola y pincha. */
public class Erizo extends TamableAnimal {
	public static final int TICKS_BOLA = 60;
	public static final float DANO_PINCHAZO = 2.0F;

	private static final EntityDataAccessor<Boolean> DATA_BOLA =
		SynchedEntityData.defineId(Erizo.class, EntityDataSerializers.BOOLEAN);

	/** 0 europeo (pardo), 1 pigmeo africano (blanquecino), 2 oscuro. */
	public static final int VARIANTES = 3;

	/** Lo que está haciendo; cada una tiene su animación. */
	public enum Accion { NINGUNA, OLFATEAR, ESCARBAR, UNTARSE, RESOPLAR, DORMIR }

	private static final EntityDataAccessor<Integer> DATA_VARIANTE =
		SynchedEntityData.defineId(Erizo.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Integer> DATA_ACCION =
		SynchedEntityData.defineId(Erizo.class, EntityDataSerializers.INT);

	private int ticksBola;
	private int ticksAccion;
	private int esperaAccion = 100;
	private int esperaResoplido;

	// lo que ve el cliente: qué hace, desde cuándo y cuánto pesa la postura (para entrar y salir con suavidad)
	private int ultimaAccion, inicioAccion;
	private float peso, pesoO, bola, bolaO, sueno, suenoO;

	public Erizo(final EntityType<? extends Erizo> type, final Level level) {
		super(type, level);
		this.setTame(false, false);
		if (!level.isClientSide()) {
			this.fijarVariante(this.random.nextInt(VARIANTES));
		}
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
		entityData.define(DATA_VARIANTE, 0);
		entityData.define(DATA_ACCION, 0);
	}

	// ---- Variantes ----

	public int variante() {
		return this.entityData.get(DATA_VARIANTE);
	}

	public void fijarVariante(final int v) {
		this.entityData.set(DATA_VARIANTE, Math.max(0, Math.min(VARIANTES - 1, v)));
	}

	@Override
	protected void addAdditionalSaveData(final ValueOutput out) {
		super.addAdditionalSaveData(out);
		out.putInt("variante", this.variante());
	}

	@Override
	protected void readAdditionalSaveData(final ValueInput in) {
		super.readAdditionalSaveData(in);
		this.fijarVariante(in.getIntOr("variante", this.variante()));
	}

	// ---- Cosas de erizo ----

	public Accion accion() {
		return Accion.values()[this.entityData.get(DATA_ACCION)];
	}

	public void empezar(final Accion accion, final int ticks) {
		this.entityData.set(DATA_ACCION, accion.ordinal());
		this.ticksAccion = ticks;
		this.getNavigation().stop();
	}

	public void terminarAccion() {
		if (this.accion() != Accion.NINGUNA) {
			this.entityData.set(DATA_ACCION, 0);
			this.esperaAccion = 100 + this.random.nextInt(200);
		}
	}

	/** Alguien que no es su dueño se le echa encima. */
	private boolean leMolestan() {
		Player p = this.level().getNearestPlayer(this, 1.6);
		return p != null && !p.isSpectator() && !p.isShiftKeyDown() && !this.isOwnedBy(p)
			&& !this.isFood(p.getMainHandItem()) && !this.isFood(p.getOffhandItem());
	}

	private boolean leOfrecenBayas() {
		Player p = this.level().getNearestPlayer(this, 8.0);
		return p != null && (this.isFood(p.getMainHandItem()) || this.isFood(p.getOffhandItem()));
	}

	private boolean sobreTierra() {
		BlockState suelo = this.level().getBlockState(this.blockPosition().below());
		return suelo.is(Blocks.GRASS_BLOCK) || suelo.is(Blocks.DIRT) || suelo.is(Blocks.PODZOL)
			|| suelo.is(Blocks.COARSE_DIRT) || suelo.is(Blocks.MOSS_BLOCK);
	}

	private void elegirAccion() {
		boolean sentado = this.isOrderedToSit();
		// Es nocturno: de día se echa siestas (domesticado, solo si está sentado).
		if (this.level().isBrightOutside() && (!this.isTame() || sentado) && this.random.nextInt(4) == 0) {
			this.empezar(Accion.DORMIR, 600 + this.random.nextInt(600));
			return;
		}
		int dado = this.random.nextInt(100);
		if (dado < 12) {
			this.empezar(Accion.UNTARSE, 100);
		} else if (dado < 50 && !sentado && this.sobreTierra()) {
			this.empezar(Accion.ESCARBAR, 70);
		} else {
			this.empezar(Accion.OLFATEAR, 48);
		}
	}

	private void tickAccion(final ServerLevel level) {
		if (this.esperaResoplido > 0) {
			this.esperaResoplido--;
		}
		Accion accion = this.accion();
		if (this.estaHechoBola() || this.isInWater() || this.isOnFire() || this.isPassenger()) {
			this.terminarAccion();
			return;
		}
		if (accion != Accion.RESOPLAR && this.esperaResoplido == 0 && this.onGround() && this.leMolestan()) {
			this.empezar(Accion.RESOPLAR, 40);
			this.esperaResoplido = 200;
			this.playSound(propio("grito", SoundEvents.FOX_SPIT), 0.8F, 1.0F);
			return;
		}
		if (accion == Accion.NINGUNA) {
			if (this.onGround() && this.getNavigation().isDone() && !this.isInLove()
					&& --this.esperaAccion <= 0 && !this.leOfrecenBayas()) {
				this.elegirAccion();
			}
			return;
		}
		this.getNavigation().stop();
		if (--this.ticksAccion <= 0) {
			this.terminarAccion();
			return;
		}
		double frente = this.yBodyRot * (Math.PI / 180.0);
		double hx = this.getX() - Math.sin(frente) * 0.35;
		double hz = this.getZ() + Math.cos(frente) * 0.35;
		switch (accion) {
			case OLFATEAR -> {
				if (this.ticksAccion % 16 == 8) {
					this.playSound(propio("bajo", SoundEvents.FOX_SNIFF), 0.5F, 0.95F + this.random.nextFloat() * 0.15F);
				}
			}
			case ESCARBAR -> {
				if (this.ticksAccion % 6 == 0 && this.sobreTierra()) {
					BlockState suelo = level.getBlockState(this.blockPosition().below());
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), hx, this.getY() + 0.05, hz, 5, 0.1, 0.02, 0.1, 0.05);
					this.playSound(suelo.getSoundType().getHitSound(), 0.3F, 1.3F);
				}
			}
			case UNTARSE -> {
				if (this.ticksAccion % 10 == 0) {
					level.sendParticles(ParticleTypes.SPIT, this.getX(), this.getY() + 0.35, this.getZ(), 2, 0.15, 0.05, 0.15, 0.01);
					this.playSound(SoundEvents.FOX_EAT, 0.3F, 1.8F);
				}
			}
			case DORMIR -> {
				Player p = this.level().getNearestPlayer(this, 4.0);
				if (p != null && p.isSprinting()) {
					this.terminarAccion();
				} else if (this.ticksAccion % 80 == 0) {
					this.playSound(propio("bajo", SoundEvents.FOX_SLEEP), 0.2F, 0.75F);
				}
			}
			default -> {}
		}
	}

	// ---- Para pintarlo ----

	/** Haciendo algo que tiene postura propia (dormir va aparte, como estado). */
	public boolean accionViva() { return this.accion() != Accion.NINGUNA && this.accion() != Accion.DORMIR; }

	public int ultimaAccion() { return this.ultimaAccion; }

	public float edadAccion(final float pt) { return this.tickCount - this.inicioAccion + pt; }

	public float pesoAccion(final float pt) { return this.pesoO + (this.peso - this.pesoO) * pt; }

	public float bolaAnim(final float pt) { return this.bolaO + (this.bola - this.bolaO) * pt; }

	public float suenoAnim(final float pt) { return this.suenoO + (this.sueno - this.suenoO) * pt; }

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
		this.terminarAccion();
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.estaHechoBola() || this.accion() != Accion.NINGUNA;
	}

	@Override
	public void tick() {
		super.tick();
		if (this.level() instanceof ServerLevel level) {
			if (this.ticksBola > 0 && --this.ticksBola == 0) {
				this.entityData.set(DATA_BOLA, false);
			}
			if (this.isAlive() && !this.isNoAi()) {
				this.tickAccion(level);
			}
		} else {
			this.pesoO = this.peso;
			this.bolaO = this.bola;
			this.suenoO = this.sueno;
			int a = this.accionViva() ? this.accion().ordinal() : 0;
			if (a != 0 && (a != this.ultimaAccion || this.peso <= 0F)) {
				this.ultimaAccion = a;
				this.inicioAccion = this.tickCount;
			}
			this.peso = Math.clamp(this.peso + (a != 0 ? 0.2F : -0.12F), 0F, 1F);
			this.bola += ((this.estaHechoBola() ? 1F : 0F) - this.bola) * 0.45F;
			this.sueno += ((this.accion() == Accion.DORMIR ? 1F : 0F) - this.sueno) * 0.15F;
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		if (this.isInvulnerableTo(level, source)) {
			return false;
		}
		this.setOrderedToSit(false);
		this.terminarAccion();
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
		if (!this.level().isClientSide()) {
			this.terminarAccion();
		}
		if (this.isTame()) {
			if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
				this.feed(player, hand, stack, 2.0F, 2.0F);
				// un sabor nuevo: a veces le da por untarse
				if (!this.level().isClientSide() && this.random.nextInt(4) == 0) {
					this.empezar(Accion.UNTARSE, 100);
				}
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
		if (cria != null) {
			Erizo madre = partner instanceof Erizo otro && this.random.nextBoolean() ? otro : this;
			cria.fijarVariante(madre.variante());
		}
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

	// ---- Sonidos (grabaciones de verdad; si faltaran, los prestados) ----

	private static SoundEvent propio(final String tipo, final SoundEvent prestado) {
		SoundEvent s = es.animales.ModSonidos.de("erizo", tipo);
		return s != null ? s : prestado;
	}

	@Override
	protected @Nullable SoundEvent getAmbientSound() {
		return this.estaHechoBola() || this.accion() == Accion.DORMIR ? null : propio("voz", SoundEvents.ARMADILLO_AMBIENT);
	}

	@Override
	protected SoundEvent getHurtSound(final DamageSource source) {
		return this.estaHechoBola() ? SoundEvents.ARMADILLO_HURT_REDUCED : propio("dano", SoundEvents.ARMADILLO_HURT);
	}

	@Override
	protected SoundEvent getDeathSound() {
		return propio("muerte", SoundEvents.ARMADILLO_DEATH);
	}

	@Override
	protected void playStepSound(final BlockPos pos, final BlockState blockState) {
		this.playSound(SoundEvents.ARMADILLO_STEP, 0.1F, 1.4F);
	}

	/** Comedero: domesticado y herido, busca uno con comida cerca. */
	@Override
	public void baseTick() {
		super.baseTick();
		if (this.level() instanceof ServerLevel level && this.isTame() && this.tickCount % 60 == 0 && this.getHealth() < this.getMaxHealth() && !this.isOrderedToSit()) {
			es.animales.block.Comedero.comerCerca(this, level);
		}
	}
}
