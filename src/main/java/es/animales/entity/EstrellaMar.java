package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Estrella de mar: si la molestas suelta un brazo y se va con los otros cuatro. Le vuelve a crecer; y a veces el brazo se hace estrella.
 */
public class EstrellaMar extends FondoBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SLIME_HURT_SMALL, SoundEvents.SLIME_DEATH_SMALL, null, 1.0F, 0.0F);
	public static final int OLA = 1, RIZAR_PUNTAS = 2, ARQUEARSE = 3, SALUDAR = 4, GIRAR = 5;
	public static final int ESP_SOLTAR = 0, ESP_ABRIR_CONCHA = 1;
	public static final int CRECER = 2400;
	private static final EntityDataAccessor<Integer> DATA_BRAZO = SynchedEntityData.defineId(EstrellaMar.class, EntityDataSerializers.INT);
	private int crece;

	public EstrellaMar(final EntityType<? extends EstrellaMar> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.07).add(Attributes.ARMOR, 2.0).add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.2; }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_BRAZO, 0);
	}

	/** El brazo que le falta o le está creciendo (1 a 5); 0 si los tiene todos. */
	public int brazo() { return this.entityData.get(DATA_BRAZO); }

	/** Uno: lo que le falta al brazo por crecer. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 ? this.crece / (float) CRECER : 0.0F; }

	@Override
	protected void objetivosPropios() {
		super.objetivosPropios();
		this.goalSelector.addGoal(5, new AccionQuietaGoal(this, ESP_ABRIR_CONCHA, 76, 1200, m -> m.isInWater() && m.onGround() && m.accion() == 0, m -> {
			if (m.getRandom().nextInt(76) == 0) {
				m.playSound(SoundEvents.TURTLE_EGG_CRACK, 0.3F, 1.3F);
			}
		}));
	}

	/** Se queda sin un brazo: ya le saldrá otro. */
	public void soltarBrazo(final ServerLevel level) {
		this.entityData.set(DATA_BRAZO, 1 + this.random.nextInt(5));
		this.crece = CRECER;
		this.terminarAccion();
		this.animacionEspecial(ESP_SOLTAR);
		this.playSound(SoundEvents.SLIME_SQUISH_SMALL, 0.7F, 1.4F);
		if (!this.isBaby() && this.random.nextInt(4) == 0) {   // el brazo suelto también es una estrella, solo que aún no lo sabe
			EstrellaMar hija = es.animales.ModEntities.ESTRELLA_MAR.create(level, EntitySpawnReason.BREEDING);
			if (hija != null) {
				hija.snapTo(this.getX(), this.getY(), this.getZ(), this.random.nextFloat() * 360F, 0F);
				hija.setBaby(true);
				hija.fijarVariante(this.variante());
				level.addFreshEntity(hija);
			}
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive() && this.brazo() == 0 && source.getEntity() != null) {
			this.soltarBrazo(level);
		}
		return golpe;
	}

	@Override
	protected void guardarPropio(final ValueOutput out) {
		out.putInt("brazo", this.brazo());
		out.putInt("crece", this.crece);
	}

	@Override
	protected void leerPropio(final ValueInput in) {
		this.entityData.set(DATA_BRAZO, in.getIntOr("brazo", 0));
		this.crece = in.getIntOr("crece", 0);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(OLA, 140);
		} else if (dado < 48) {
			this.empezarAccion(RIZAR_PUNTAS, 102);
		} else if (dado < 66) {
			this.empezarAccion(ARQUEARSE, 110);
		} else if (dado < 82) {
			this.empezarAccion(SALUDAR, 100);
		} else {
			this.empezarAccion(GIRAR, 120);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 70 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.1; case 3 -> 0.85; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.crece > 0 && --this.crece == 0) {
			this.entityData.set(DATA_BRAZO, 0);
			this.heal(2.0F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.KELP) || s.is(ItemTags.FISHES);
	}
}
