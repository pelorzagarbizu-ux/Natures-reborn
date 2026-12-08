package es.animales.entity;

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
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.07)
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
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean yaEscondida = this.escondida();
		this.escondida = TICKS_ESCONDIDA;
		if (!yaEscondida) {
			this.entityData.set(DATA_ESCONDIDA, true);
			this.playSound(SoundEvents.ARMADILLO_ROLL, 0.8F, 0.5F);
		}
		return super.hurtServer(level, source, yaEscondida ? damage * 0.2F : damage);
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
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
