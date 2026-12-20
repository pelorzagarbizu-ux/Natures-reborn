package es.animales.entity;

import es.animales.port.ValueOutput;
import es.animales.port.ValueInput;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Tortuga gigante: pacífica y lentísima. Si la atacan, mete cabeza y patas en el caparazón y casi no le hacen daño. */
public class TortugaGigante extends AnimalBase {
	public static final int TICKS_ESCONDIDA = 100;
	private static final EntityDataAccessor<Boolean> DATA_ESCONDIDA = SynchedEntityData.defineId(TortugaGigante.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.TURTLE_AMBIENT_LAND, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH,
		SoundEvents.TURTLE_SHAMBLE, 0.55F, 0.3F);
	private int escondida;

	public TortugaGigante(final EntityType<? extends TortugaGigante> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.07)
			.add(Attributes.KNOCKBACK_RESISTANCE, 0.9).add(Attributes.ARMOR, 6.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.2; }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_ESCONDIDA, false);
	}

	public boolean escondida() { return this.entityData.get(DATA_ESCONDIDA); }

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		boolean yaEscondida = this.escondida();
		this.escondida = TICKS_ESCONDIDA;
		if (!yaEscondida) {
			this.entityData.set(DATA_ESCONDIDA, true);
			this.playSound(SoundEvents.ARMADILLO_ROLL, 0.8F, 0.5F);
		}
		return super.hurt(source, yaEscondida ? damage * 0.2F : damage);
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.1 : this.variante() == 2 ? 0.9 : this.variante() == 3 ? 0.6 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.escondida > 0 && --this.escondida == 0) {
			this.entityData.set(DATA_ESCONDIDA, false);
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.escondida();
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.escondida() ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ESTIRAR_CUELLO = 1, COMER = 2, ASOLEARSE = 3, BOSTEZAR = 4, RASCARSE = 5;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24 && this.onGround() && !this.isInWater() && !this.escondida()) {
			this.empezarAccion(ESTIRAR_CUELLO, 120);
		} else if (dado >= 24 && dado < 50 && this.onGround() && !this.isInWater() && !this.escondida()) {
			this.empezarAccion(COMER, 140);
		} else if (dado >= 50 && dado < 68 && this.onGround() && !this.isInWater() && !this.escondida()) {
			this.empezarAccion(ASOLEARSE, 220);
		} else if (dado >= 68 && dado < 80 && this.onGround() && !this.isInWater() && !this.escondida()) {
			this.empezarAccion(BOSTEZAR, 80);
		} else if (dado >= 80 && dado < 94 && this.onGround() && !this.isInWater() && !this.escondida()) {
			this.empezarAccion(RASCARSE, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 68 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.CACTUS) || s.is(Items.MELON_SLICE);
	}

	// guarda si estaba escondida en el caparazón y cuánto le queda
	@Override
	protected void guardarPropio(final net.minecraft.world.level.storage.ValueOutput out) {
		out.putInt("escondida", this.escondida);
	}

	@Override
	protected void leerPropio(final net.minecraft.world.level.storage.ValueInput in) {
		this.escondida = in.getIntOr("escondida", 0);
		this.entityData.set(DATA_ESCONDIDA, this.escondida > 0);
	}
}
