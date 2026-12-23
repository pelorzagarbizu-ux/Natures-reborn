package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import es.animales.AnimalesMod;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

/**
 * Base común de los animales del mod: carácter (pacífico, neutral o agresivo), sonidos,
 * comida para criar, animación de ataque y hasta tres animaciones especiales propias.
 * Cada animal concreto añade encima su aspecto y su comportamiento particular.
 */
public abstract class AnimalBase extends TamableAnimal {
	public enum Caracter { PACIFICO, NEUTRAL, AGRESIVO }

	/** Sonidos del juego elegidos para cada animal, con su tono. */
	public record Sonidos(@Nullable SoundEvent ambiente, SoundEvent herido, SoundEvent muerte,
			@Nullable SoundEvent paso, float tono, float volumenPaso) {}

	public static final byte EVENTO_ATAQUE = 4;
	public static final byte EVENTO_ESPECIAL_0 = 90;   // lejos de los eventos del juego (el 60 es el humo al morir)

	private static final EntityDataAccessor<Boolean> DATA_ACECHO = SynchedEntityData.defineId(AnimalBase.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Integer> DATA_VARIANTE = SynchedEntityData.defineId(AnimalBase.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Integer> DATA_TINTE = SynchedEntityData.defineId(AnimalBase.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Integer> DATA_ACCION = SynchedEntityData.defineId(AnimalBase.class, EntityDataSerializers.INT);
	/** Los valores 1..3 de {@link #objetivoValor} (4 bits cada uno): los calcula el servidor, que es quien sabe a quién persigue cada uno. */
	private static final EntityDataAccessor<Integer> DATA_ESTADO = SynchedEntityData.defineId(AnimalBase.class, EntityDataSerializers.INT);
	private static final EntityDataAccessor<Boolean> DATA_EN_DUENO = SynchedEntityData.defineId(AnimalBase.class, EntityDataSerializers.BOOLEAN);
	private int ticksMontado;
	private boolean duenoAgachado;
	private static final AttributeModifier LENTO_ACECHO = new AttributeModifier(AnimalesMod.id("acecho"), -0.55, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	private @Nullable LivingEntity ultimoObjetivo;
	private float acechoAnim, acechoAnimO;
	private final float[] valorAnim = new float[4];
	private final float[] valorAnimO = new float[4];

	public final AnimationState ataque = new AnimationState();
	public final AnimationState[] especial = { new AnimationState(), new AnimationState(), new AnimationState() };

	protected AnimalBase(final EntityType<? extends AnimalBase> type, final Level level) {
		super(type, level);
		this.setTame(false, false);
		if (!level.isClientSide() && this.variantes() > 1) {
			this.entityData.set(DATA_VARIANTE, this.elegirVariante());
		}
		if (this.anfibio() || this.acuatico()) {
			this.moveControl = new SmoothSwimmingMoveControl<>(this, 85, 10, 0.1F, 0.5F, true);
			this.lookControl = new SmoothSwimmingLookControl(this, 20);
			this.setPathfindingMalus(PathType.WATER, 0.0F);
		}
		if (this.vuela()) {
			this.moveControl = new FlyingMoveControl<>(this, 20, this.flotaEnElAire());
			this.setPathfindingMalus(PathType.WATER, -1.0F);
		}
	}

	/** Solo vive en el agua: fuera de ella se seca y le hace daño. */
	protected boolean acuatico() { return false; }

	/** Se queda quieto en el aire (colibrí, murciélagos); las demás aves bajan planeando y se posan. */
	protected boolean flotaEnElAire() {
		String id = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(this.getType()).getPath();
		return id.equals("colibri") || id.equals("libelula") || id.startsWith("murcielago");
	}

	/** Vuela (con atributo de velocidad de vuelo). */
	protected boolean vuela() { return false; }

	@Override
	public boolean canBreatheUnderwater() {
		return this.acuatico() || super.canBreatheUnderwater();
	}

	@Override
	public void baseTick() {
		super.baseTick();
		if (this.acuatico() && this.isAlive() && !this.isInWater() && this.level() instanceof ServerLevel sl && this.tickCount % 20 == 0) {
			this.hurtServer(sl, this.damageSources().dryOut(), 2.0F);
		}
	}

	/** Los anfibios nadan y bucean con soltura y aguantan mucho la respiración. */
	protected boolean anfibio() { return false; }

	@Override
	protected PathNavigation createNavigation(final Level level) {
		if (this.vuela()) {
			FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
			nav.setCanFloat(true);
			return nav;
		}
		if (this.acuatico()) {
			return new WaterBoundPathNavigation(this, level);
		}
		return this.anfibio() ? new AmphibiousPathNavigation(this, level) : super.createNavigation(level);
	}

	@Override
	protected void travelInWater(final Vec3 input, final double baseGravity, final boolean isFalling, final double oldY) {
		if (this.anfibio() || this.acuatico()) {
			double len = input.length();
			if (len > 1.0E-4) {
				// la velocidad máxima es lineal con el atributo (antes se elevaba al cuadrado: los grandes volaban y los pequeños no avanzaban)
				double base = this.getSpeed() / 0.1;
				double maxima = this.acuatico() ? base * 0.115 : 0.05 + base * 0.25;
				this.moveRelative((float) (maxima / 9.0), input.scale(1.0 / len));
			}
			if (this.anfibio() && this.horizontalCollision && !this.getNavigation().isDone()) {
				this.setDeltaMovement(this.getDeltaMovement().add(0.0, 0.04, 0.0));   // para salir a la orilla sin dar saltos
			}
			this.move(MoverType.SELF, this.getDeltaMovement());
			this.setDeltaMovement(this.getDeltaMovement().scale(0.9));
		} else {
			super.travelInWater(input, baseGravity, isFalling, oldY);
		}
	}

	@Override
	public int getMaxAirSupply() {
		return this.anfibio() ? 6000 : super.getMaxAirSupply();
	}

	@Override
	public boolean isPushedByFluid() {
		return !this.anfibio() && !this.acuatico() && super.isPushedByFluid();
	}

	public abstract Caracter caracter();

	/** Los cazadores que acechan se agachan y avanzan despacio hasta estar cerca de su presa. */
	protected boolean acecha() { return false; }

	/** Distancia a la que dejan de acechar y se lanzan. */
	protected double distanciaAtaque() { return 5.0; }

	/** Se llama una vez cuando el animal fija un objetivo nuevo (rugido, aviso...). */
	protected void alVerObjetivo(final LivingEntity objetivo) {}

	public boolean estaAcechando() { return this.entityData.get(DATA_ACECHO); }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder entityData) {
		super.defineSynchedData(entityData);
		entityData.define(DATA_ACECHO, false);
		entityData.define(DATA_VARIANTE, 0);
		entityData.define(DATA_TINTE, -1);
		entityData.define(DATA_EN_DUENO, false);
		entityData.define(DATA_ACCION, 0);
		entityData.define(DATA_ESTADO, 0);
	}

	// ---- acciones propias: cosas que el animal hace cuando está tranquilo ----
	private int ticksAccion, duracionAccion, esperaAccion = 100;
	private int ultimaAccion, edadAccion;
	private float pesoAccion, pesoAccionO;

	/** Si tiene acciones propias (cada animal las elige en buscarAccion). */
	protected boolean tieneAcciones() { return false; }

	/** Elige y empieza una acción (0 es ninguna). */
	protected void buscarAccion(final ServerLevel level) {}

	/** Efectos de la acción en curso: partículas y sonidos. "pasados" son los ticks desde que empezó. */
	protected void durante(final ServerLevel level, final int accion, final int pasados) {}

	/** Puede ponerse con sus cosas: con los pies en el suelo o, los de mar, en el agua. */
	public boolean enSuSitio() { return this.onGround() || this.posado || this.acuatico() && this.isInWater(); }

	public int accion() { return this.entityData.get(DATA_ACCION); }

	public void empezarAccion(final int accion, final int ticks) {
		this.entityData.set(DATA_ACCION, accion);
		this.ticksAccion = this.duracionAccion = ticks;
		this.getNavigation().stop();
	}

	public void terminarAccion() {
		if (this.accion() != 0) {
			this.entityData.set(DATA_ACCION, 0);
			this.esperaAccion = 120 + this.random.nextInt(240);
		}
	}

	private void tickAccion(final ServerLevel level) {
		boolean interrumpe = this.getTarget() != null || this.hurtTime > 0 || this.isUnderWater() && !this.acuatico() || this.isPassenger()
			|| this.isOrderedToSit() || this.isInLove();
		int accion = this.accion();
		if (accion != 0) {
			if (interrumpe || --this.ticksAccion <= 0) {
				this.terminarAccion();
			} else {
				this.durante(level, accion, this.duracionAccion - this.ticksAccion);
			}
		} else if (!interrumpe && this.enSuSitio() && (this.acuatico() || this.getNavigation().isDone()) && --this.esperaAccion <= 0) {
			this.esperaAccion = 120 + this.random.nextInt(240);
			this.buscarAccion(level);
		}
	}

	/** En el cliente: la postura entra y sale suavemente. */
	private void suavizarAccion() {
		int accion = this.accion();
		if (accion != 0 && accion != this.ultimaAccion) {
			this.ultimaAccion = accion;
			this.edadAccion = 0;
			this.pesoAccion = 0;
		} else if (accion != 0 && this.pesoAccion < 0.05F) {
			this.edadAccion = 0;
		}
		this.edadAccion++;
		this.pesoAccionO = this.pesoAccion;
		this.pesoAccion += ((accion != 0 ? 1.0F : 0.0F) - this.pesoAccion) * 0.18F;
	}

	public float pesoAccion(final float pt) { return this.pesoAccionO + (this.pesoAccion - this.pesoAccionO) * pt; }
	public int ultimaAccion() { return this.ultimaAccion; }
	public float edadAccion(final float pt) { return this.edadAccion + pt; }

	private final class AccionGoal extends net.minecraft.world.entity.ai.goal.Goal {
		AccionGoal() {
			this.setFlags(java.util.EnumSet.of(Flag.MOVE, Flag.LOOK));
		}

		@Override public boolean canUse() { return AnimalBase.this.accion() != 0; }
		@Override public void start() { AnimalBase.this.getNavigation().stop(); }
		@Override public void tick() { AnimalBase.this.getNavigation().stop(); }
		@Override public void stop() { AnimalBase.this.terminarAccion(); }
	}

	// ---- variantes de aspecto y tinte ----

	/** Cuántas texturas distintas tiene (la cebra tiene varias). */
	public int variantes() { return 1; }

	public int variante() { return this.entityData.get(DATA_VARIANTE); }

	/** Qué variante sale al nacer o aparecer (por defecto, todas igual de probables; las raras lo cambian). */
	protected int elegirVariante() { return this.random.nextInt(this.variantes()); }

	/** Para la trampa-jaula: conserva el aspecto del animal al soltarlo. */
	public void fijarVariante(final int v) { this.entityData.set(DATA_VARIANTE, Math.max(0, Math.min(this.variantes() - 1, v))); }

	// ---- collar con nombre: el dueño no le hace daño ----
	private boolean collar;

	public boolean tieneCollar() { return this.collar; }

	public void ponerCollar() { this.collar = true; }

	/** Color con el que se tiñe el modelo (camaleón, pulpo), o -1 si no se tiñe. */
	public int tinte() { return this.entityData.get(DATA_TINTE); }

	protected void ponerTinte(final int color) { this.entityData.set(DATA_TINTE, color); }

	@Override
	protected void addAdditionalSaveData(final ValueOutput out) {
		super.addAdditionalSaveData(out);
		out.putInt("variante", this.variante());
		out.putBoolean("collar", this.collar);
		this.guardarPropio(out);
	}

	@Override
	protected void readAdditionalSaveData(final ValueInput in) {
		super.readAdditionalSaveData(in);
		this.entityData.set(DATA_VARIANTE, in.getIntOr("variante", this.variante()));
		this.collar = in.getBooleanOr("collar", false);
		this.leerPropio(in);
	}

	/** Para que cada animal guarde lo suyo. */
	protected void guardarPropio(final ValueOutput out) {}
	protected void leerPropio(final ValueInput in) {}

	// ---- trepadores (los mueve TroncoGoal, en el servidor) ----
	private boolean agarrado, saltando;

	public void trepar(final boolean agarrado, final boolean saltando) {
		this.agarrado = agarrado;
		this.saltando = saltando;
	}

	/** Cada tick que pasa quieto agarrado al tronco. */
	public void enTronco(final ServerLevel level, final int ticks) {}

	/** Está sujeto a un tronco. */
	public boolean agarrado() { return this.agarrado; }
	private boolean bajando, posado;

	/** Baja del tronco (los que saben, cabeza abajo). */
	public void bajar(final boolean si) { this.bajando = si; }
	public boolean bajando() { return this.agarrado && this.bajando; }

	/** Insectos: posado en una flor o encima de alguien (lo lleva PosarseGoal). */
	public void posar(final boolean si) { this.posado = si; }
	public boolean posado() { return this.posado; }
	/** Cada tick que pasa posado; flor es null si está encima de una persona. */
	public void enFlor(final ServerLevel level, final @Nullable BlockPos flor, final int ticks) {}

	/** Va por el aire de un tronco a otro. */
	public boolean saltando() { return this.saltando; }

	// ---- domesticación ----

	/** Si se puede domesticar con comida (false para la mayoría). */
	public boolean domesticable() { return false; }

	/** Comida que lo domestica. */
	public boolean comidaDomesticar(final ItemStack s) { return false; }

	/** Una de cada N veces que se le da la comida queda domesticado. */
	protected int dificultadDomesticar() { return 3; }

	/** Lo que hace por su dueño cada tick mientras está domesticado (en el servidor). */
	protected void ayudarDueno(final ServerLevel level, final LivingEntity dueno) {}

	/** Si se le puede subir al hombro o al cuello del dueño (agachado y con la mano vacía). */
	public boolean seSubeAlDueno() { return false; }

	/** Altura sobre los pies del jugador y desplazamiento lateral (bloques) al ir subido. */
	protected Vec3 posicionEnDueno() { return new Vec3(0, 1.3, 0); }

	public boolean subidoAlDueno() { return this.entityData.get(DATA_EN_DUENO); }

	@Override
	public InteractionResult mobInteract(final Player player, final InteractionHand hand) {
		if (!this.domesticable()) {
			return super.mobInteract(player, hand);
		}
		ItemStack stack = player.getItemInHand(hand);
		if (this.isTame()) {
			if (this.isOwnedBy(player) && this.seSubeAlDueno() && stack.isEmpty() && player.isShiftKeyDown() && !this.isBaby()) {
				if (!this.level().isClientSide() && !this.subidoAlDueno()) {
					for (AnimalBase otro : Util.cerca(player, AnimalBase.class, 4)) {
						if (otro.subidoAlDueno() && otro.isOwnedBy(player) && otro.posicionEnDueno().x == this.posicionEnDueno().x) {
							return InteractionResult.PASS;   // ese hueco (cuello u hombro) ya está ocupado
						}
					}
					this.setOrderedToSit(false);
					this.entityData.set(DATA_EN_DUENO, true);
					this.ticksMontado = 0;
					this.duenoAgachado = true;
					this.playSound(net.minecraft.sounds.SoundEvents.ARMOR_EQUIP_LEATHER.value(), 0.6F, 1.5F);
				}
				return InteractionResult.SUCCESS;
			}
			if ((this.isFood(stack) || this.comidaDomesticar(stack)) && this.getHealth() < this.getMaxHealth()) {
				this.feed(player, hand, stack, 2.0F, 2.0F);
				return InteractionResult.SUCCESS;
			}
			InteractionResult result = super.mobInteract(player, hand);
			if (!result.consumesAction() && this.isOwnedBy(player)) {
				this.setOrderedToSit(!this.isOrderedToSit());
				this.jumping = false;
				this.navigation.stop();
				this.setTarget(null);
				return InteractionResult.SUCCESS.withoutItem();
			}
			return result;
		}
		if (this.comidaDomesticar(stack) && !this.isBaby()) {
			if (!this.level().isClientSide()) {
				stack.consume(1, player);
				if (this.random.nextInt(this.dificultadDomesticar()) == 0) {
					this.tame(player);
					this.navigation.stop();
					this.setTarget(null);
					this.setOrderedToSit(true);
					this.level().broadcastEntityEvent(this, (byte) 7);
				} else {
					this.level().broadcastEntityEvent(this, (byte) 6);
				}
			}
			return InteractionResult.SUCCESS;
		}
		return super.mobInteract(player, hand);
	}

	/** Pegado al cuello u hombro del dueño: se coloca cada tick (en servidor y cliente) donde toca, sin físicas. */
	private void seguirEnDueno() {
		if (!this.level().isClientSide() && !this.seSubeAlDueno()) {   // p. ej. el dueño soltó el guante de cetrería
			this.bajarDelDueno();
			return;
		}
		if (!(this.getOwner() instanceof Player p) || !p.isAlive() || p.isSpectator() || p.level() != this.level()) {
			if (!this.level().isClientSide()) {
				this.bajarDelDueno();
			}
			return;
		}
		Vec3 o = this.posicionEnDueno();
		double dy = o.y + (p.isShiftKeyDown() ? -0.3 : 0.0);
		float a = p.yBodyRot * Mth.DEG_TO_RAD, ao = p.yBodyRotO * Mth.DEG_TO_RAD;
		this.setPos(p.getX() - Math.cos(a) * o.x, p.getY() + dy, p.getZ() - Math.sin(a) * o.x);
		this.xo = p.xo - Math.cos(ao) * o.x;
		this.yo = p.yo + dy;
		this.zo = p.zo - Math.sin(ao) * o.x;
		this.xOld = this.xo; this.yOld = this.yo; this.zOld = this.zo;
		this.setYRot(p.yBodyRot);
		this.yRotO = p.yBodyRotO;
		this.yBodyRot = p.yBodyRot;
		this.yBodyRotO = p.yBodyRotO;
		this.yHeadRot = p.getYHeadRot();
		this.yHeadRotO = p.yHeadRotO;
		this.setDeltaMovement(Vec3.ZERO);
		this.fallDistance = 0;
		this.noPhysics = true;
		if (!this.level().isClientSide()) {
			this.ticksMontado++;
			boolean agachado = p.isShiftKeyDown();
			// se baja cuando el dueño vuelve a agacharse (un momento después de subirse)
			if (agachado && !this.duenoAgachado && this.ticksMontado > 20) {
				this.bajarDelDueno();
			}
			this.duenoAgachado = agachado;
		}
	}

	public void bajarDelDueno() {
		this.entityData.set(DATA_EN_DUENO, false);
		this.noPhysics = false;
		if (this.getOwner() instanceof Player p) {
			this.snapTo(p.getX(), p.getY(), p.getZ(), p.getYRot(), 0);
		}
	}

	/** Para las pruebas y el comando: subirlo directamente al dueño. */
	public void subirAlDueno() {
		this.entityData.set(DATA_EN_DUENO, true);
		this.ticksMontado = 0;
		this.duenoAgachado = true;
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.subidoAlDueno();
	}

	@Override
	public boolean isPickable() {
		return !this.subidoAlDueno() && super.isPickable();
	}

	@Override
	public boolean isPushable() {
		return !this.subidoAlDueno() && super.isPushable();
	}

	@Override
	public boolean isInvulnerableTo(final ServerLevel level, final DamageSource source) {
		// subido al dueño no le afectan los golpes que recibe el jugador alrededor
		return this.subidoAlDueno() && (source.getEntity() == this.getOwner() || source.is(net.minecraft.tags.DamageTypeTags.IS_FALL)
			|| source.is(net.minecraft.tags.DamageTypeTags.IS_FIRE)
			|| source.is(net.minecraft.tags.DamageTypeTags.IS_DROWNING))
			|| (this.collar && this.getOwner() != null && source.getEntity() == this.getOwner())
			|| super.isInvulnerableTo(level, source);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		LivingEntity objetivo = this.getTarget();
		if (objetivo != null && objetivo != this.ultimoObjetivo) {
			this.alVerObjetivo(objetivo);
		}
		this.ultimoObjetivo = objetivo;
		if (this.isTame() && this.getOwner() instanceof LivingEntity dueno && dueno.isAlive()) {
			this.ayudarDueno(level, dueno);
		}
		if (this.acecha()) {
			boolean acechar = objetivo != null && objetivo.isAlive() && this.distanceTo(objetivo) > this.distanciaAtaque();
			this.entityData.set(DATA_ACECHO, acechar);
			AttributeInstance vel = this.getAttribute(Attributes.MOVEMENT_SPEED);
			if (vel != null) {
				if (acechar && !vel.hasModifier(LENTO_ACECHO.id())) {
					vel.addTransientModifier(LENTO_ACECHO);
				} else if (!acechar && vel.hasModifier(LENTO_ACECHO.id())) {
					vel.removeModifier(LENTO_ACECHO.id());
				}
			}
		}
	}

	public abstract Sonidos sonidos();

	/** Velocidad al perseguir a su presa. */
	protected double velocidadAtaque() { return 1.2; }

	/** Velocidad al huir (solo pacíficos). */
	protected double velocidadHuida() { return 1.6; }

	/** Si al ser atacado avisa a los de su especie cercanos (manadas). */
	protected boolean defiendeEnGrupo() { return false; }

	/** Condición extra para que un agresivo vaya a por un jugador (p. ej. solo de noche). */
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) { return true; }

	@Override
	protected void registerGoals() {
		if (!this.anfibio() && !this.acuatico()) {
			this.goalSelector.addGoal(0, new FloatGoal(this));
		}
		if (this.caracter() == Caracter.PACIFICO) {
			this.goalSelector.addGoal(1, new PanicGoal(this, this.velocidadHuida()));
		} else {
			this.goalSelector.addGoal(2, new MeleeAttackGoal(this, this.velocidadAtaque(), true));
			HurtByTargetGoal defensa = new HurtByTargetGoal(this);
			this.targetSelector.addGoal(1, this.defiendeEnGrupo() ? defensa.setAlertOthers() : defensa);
		}
		if (this.caracter() == Caracter.AGRESIVO) {
			this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
				(objetivo, level) -> level.getDifficulty() != Difficulty.PEACEFUL && !this.isBaby() && !this.isTame() && this.quiereCazar(objetivo, level)));
		}
		if (this.domesticable()) {
			this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
			this.goalSelector.addGoal(5, new es.animales.entity.ai.SeguirDuenoGoal(this, 1.15, 8.0F, 2.5F));
		}
		this.goalSelector.addGoal(3, new BreedGoal(this, 1.0));
		this.goalSelector.addGoal(4, new TemptGoal(this, 1.1, st -> this.isFood(st) || this.comidaDomesticar(st), false));
		this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1));
		if (this.tieneAcciones()) {
			this.goalSelector.addGoal(5, new AccionGoal());
		}
		this.objetivosPropios();
		// comportamientos comunes: juego de las crías, manadas y huida de los depredadores
		this.goalSelector.addGoal(5, new es.animales.entity.ai.JugarGoal(this));
		if (this.caracter() != Caracter.AGRESIVO) {
			this.goalSelector.addGoal(6, new es.animales.entity.ai.ManadaGoal(this));
		}
		if (this.caracter() == Caracter.PACIFICO && !this.acuatico()) {
			// huyen de los cazadores del mod que sean bastante más grandes que ellos
			this.goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.AvoidEntityGoal<>(this, AnimalBase.class,
				8.0F, 1.1, this.velocidadHuida(), o -> !this.isTame() && o instanceof AnimalBase cazador && this.leTeme(cazador)
					&& cazador.caracter() == Caracter.AGRESIVO && !cazador.isBaby() && !cazador.isTame()
					&& cazador.getBbWidth() > this.getBbWidth() * 1.2F));
		}
		if (this.vuela()) {
			this.goalSelector.addGoal(7, new es.animales.entity.ai.VueloGoal(this));
		} else if (this.acuatico()) {
			this.goalSelector.addGoal(7, new RandomSwimmingGoal(this, 1.0, 10));
		} else if (this.anfibio()) {
			this.goalSelector.addGoal(7, new RandomSwimmingGoal(this, 1.0, 30));
			this.goalSelector.addGoal(7, new net.minecraft.world.entity.ai.goal.RandomStrollGoal(this, 1.0));
		} else {
			this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
		}
		this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
	}

	/** Los pacíficos huyen de los cazadores grandes; aquí se quitan los que para él son la merienda. */
	protected boolean leTeme(final AnimalBase cazador) { return true; }

	/** Para añadir objetivos propios del animal (prioridad 1-6). */
	protected void objetivosPropios() {}

	@Override
	public void tick() {
		super.tick();
		if (this.vuela() && !this.flotaEnElAire() && !this.onGround() && this.getDeltaMovement().y < 0 && !this.isNoGravity()) {
			this.setDeltaMovement(this.getDeltaMovement().multiply(1.0, 0.6, 1.0));   // baja planeando, como los loros
		}
		// comedero: los domesticados heridos buscan uno con comida cerca (aunque estén quietos haciendo algo)
		if (this.level() instanceof ServerLevel sl && this.isTame() && this.tickCount % 60 == 0 && this.getHealth() < this.getMaxHealth()
				&& !this.isOrderedToSit() && !this.subidoAlDueno()) {
			es.animales.block.Comedero.comerCerca(this, sl);
		}
		if (this.subidoAlDueno()) {
			this.seguirEnDueno();
		} else if (this.noPhysics && !this.isSpectator()) {
			this.noPhysics = false;
		}
		if (this.level() instanceof ServerLevel sl && this.tieneAcciones() && this.isAlive() && !this.isNoAi()) {
			this.tickAccion(sl);
		}
		if (this.level().isClientSide()) {
			this.suavizarAccion();
			this.acechoAnimO = this.acechoAnim;
			this.acechoAnim += ((this.estaAcechando() ? 1.0F : 0.0F) - this.acechoAnim) * 0.2F;
			for (int i = 1; i < 4; i++) {
				this.valorAnimO[i] = this.valorAnim[i];
				this.valorAnim[i] += ((this.entityData.get(DATA_ESTADO) >> (4 * i) & 15) / 15F - this.valorAnim[i]) * 0.2F;
			}
		} else {
			int estado = 0;
			for (int i = 1; i < 4; i++) {
				estado |= Math.round(Mth.clamp(this.forzado == i ? 1F : this.objetivoValor(i), 0F, 1F) * 15F) << (4 * i);
			}
			if (this.entityData.get(DATA_ESTADO) != estado) {
				this.entityData.set(DATA_ESTADO, estado);
			}
		}
		// en pacífico los agresivos se calman
		if (!this.level().isClientSide() && this.caracter() == Caracter.AGRESIVO
				&& this.level().getDifficulty() == Difficulty.PEACEFUL && this.getTarget() instanceof Player) {
			this.setTarget(null);
		}
	}

	@Override
	public boolean doHurtTarget(final ServerLevel level, final Entity target) {
		boolean golpe = super.doHurtTarget(level, target);
		if (golpe) {
			level.broadcastEntityEvent(this, EVENTO_ATAQUE);
			if (target instanceof LivingEntity vivo) {
				this.alGolpear(level, vivo);
			}
		}
		return golpe;
	}

	/** Efectos extra del mordisco o zarpazo (veneno, empujón...). */
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {}

	/** Lanza la animación especial i en todos los clientes. */
	public void animacionEspecial(final int i) {
		this.level().broadcastEntityEvent(this, (byte) (EVENTO_ESPECIAL_0 + i));
	}

	@Override
	public void handleEntityEvent(final byte id) {
		if (id == EVENTO_ATAQUE) {
			this.ataque.start(this.tickCount);
		} else if (id >= EVENTO_ESPECIAL_0 && id < EVENTO_ESPECIAL_0 + this.especial.length) {
			this.especial[id - EVENTO_ESPECIAL_0].start(this.tickCount);
		} else {
			super.handleEntityEvent(id);
		}
	}

	/**
	 * Valores sueltos que el modelo usa para animar (0..3). Los calcula el servidor y llegan suavizados al cliente.
	 * El 0 es lo agachado que va al acechar (0..1); los demás los usa cada animal.
	 */
	public float valorRender(final int i, final float partialTicks) {
		if (i == 0) {
			return this.acechoAnimO + (this.acechoAnim - this.acechoAnimO) * partialTicks;
		}
		return this.valorAnimO[i] + (this.valorAnim[i] - this.valorAnimO[i]) * partialTicks;
	}

	private int forzado;

	/** Para las pruebas: deja puesto el estado i (0: ninguno). */
	public void forzarValor(final int i) { this.forzado = i; }

	/** Hacia dónde tiende cada valor de animación 1..3 (se calcula en el servidor). */
	protected float objetivoValor(final int i) { return 0.0F; }

	@SuppressWarnings("unchecked")
	@Override
	public @Nullable AgeableMob getBreedOffspring(final ServerLevel level, final AgeableMob partner) {
		AgeableMob cria = ((EntityType<? extends AgeableMob>) this.getType()).create(level, EntitySpawnReason.BREEDING);
		// la cría sale a su padre o a su madre
		if (cria instanceof AnimalBase a && this.variantes() > 1) {
			AnimalBase de = partner instanceof AnimalBase otro && this.random.nextBoolean() ? otro : this;
			a.fijarVariante(de.variante());
		}
		if (cria instanceof AnimalBase a && this.isTame()) {
			a.setOwnerReference(this.getOwnerReference());
			a.setTame(true, true);
		}
		return cria;
	}

	@Override
	public boolean canMate(final Animal other) {
		return other instanceof AnimalBase o && o.isTame() == this.isTame() && super.canMate(other);
	}

	@Override
	public abstract boolean isFood(ItemStack itemStack);

	// ---- sonidos ----

	/** Sonido grabado de este animal (voz, grito, dano, muerte, bajo) o null si aún usa los prestados. */
	protected @Nullable SoundEvent propio(final String tipo) {
		String id = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(this.getType()).getPath();
		SoundEvent s = es.animales.ModSonidos.de(id, tipo);
		return s != null || tipo.equals("voz") ? s : es.animales.ModSonidos.de(id, "voz");
	}

	@Override
	protected @Nullable SoundEvent getAmbientSound() {
		SoundEvent s = this.propio("voz");
		return s != null ? s : this.sonidos().ambiente();
	}

	@Override
	protected SoundEvent getHurtSound(final DamageSource source) {
		SoundEvent s = this.propio("dano");
		return s != null ? s : this.sonidos().herido();
	}

	@Override
	protected SoundEvent getDeathSound() {
		SoundEvent s = this.propio("muerte");
		return s != null ? s : this.sonidos().muerte();
	}

	/** Las grabaciones de verdad son largas: que no se pasen el día hablando. */
	@Override
	public int getAmbientSoundInterval() { return this.propio("voz") != null ? 320 : super.getAmbientSoundInterval(); }

	@Override
	public float getVoicePitch() {
		float cria = this.isBaby() ? 1.3F : 1.0F;
		if (this.propio("voz") != null) {   // la grabación ya tiene su tono: solo una pizca de variación
			return (1.0F + (this.random.nextFloat() - 0.5F) * 0.12F) * cria;
		}
		return super.getVoicePitch() * this.sonidos().tono() * cria;
	}

	private int ultimaLlamada = -100;

	/** Suena con su voz grabada (voz, grito o bajo), sin pisar la anterior si aún está sonando. */
	public void llamar(final String tipo, final float volumen) {
		SoundEvent s = this.propio(tipo);
		if (s != null) {
			this.llamar(s, volumen);
		}
	}

	private void llamar(final SoundEvent s, final float volumen) {
		if (this.tickCount - this.ultimaLlamada >= 30) {
			this.ultimaLlamada = this.tickCount;
			super.playSound(s, volumen, this.getVoicePitch());
		}
	}

	/** Las acciones que rugían, aullaban o gruñían con la voz de otra criatura usan ahora la suya. */
	@Override
	public void playSound(final SoundEvent sonido, final float volumen, final float tono) {
		String tipo = es.animales.ModSonidos.tipoDe(sonido, volumen);
		SoundEvent s = tipo != null ? this.propio(tipo) : null;
		if (s != null) {
			if (tipo.equals("dano") || tipo.equals("muerte")) {
				super.playSound(s, volumen, this.getVoicePitch());
			} else {
				this.llamar(s, volumen);
			}
		} else {
			super.playSound(sonido, volumen, tono);
		}
	}

	@Override
	protected void playStepSound(final BlockPos pos, final BlockState state) {
		Sonidos s = this.sonidos();
		if (s.paso() != null) {
			this.playSound(s.paso(), s.volumenPaso(), s.tono());
		} else {
			super.playStepSound(pos, state);
		}
	}
}
