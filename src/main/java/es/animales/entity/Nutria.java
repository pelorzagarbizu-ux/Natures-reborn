package es.animales.entity;

import es.animales.port.ValueOutput;
import es.animales.port.ValueInput;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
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

/** Nutria: pacífica y nadadora. Bucea, pesca un pez de vez en cuando y sale a comérselo a la orilla. Flota boca arriba. */
public class Nutria extends AnimalBase {
	public static final int ESP_COMER = 0;
	private static final EntityDataAccessor<Boolean> DATA_PEZ = SynchedEntityData.defineId(Nutria.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.6F, 0.1F);
	private int comiendo;

	public Nutria(final EntityType<? extends Nutria> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.25);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.COD) || s.is(Items.SALMON); }

	/** Domesticada: cuando nada cerca de su dueño pesca de vez en cuando y le lleva el pez. */
	@Override
	protected void ayudarDueno(final ServerLevel level, final net.minecraft.world.entity.LivingEntity dueno) {
		if (this.llevaPez() && this.distanceTo(dueno) < 2.5) {
			level.addFreshEntity(new net.minecraft.world.entity.item.ItemEntity(level, dueno.getX(), dueno.getY() + 0.3, dueno.getZ(),
				new ItemStack(this.random.nextInt(4) == 0 ? Items.SALMON : Items.COD)));
			this.entityData.set(DATA_PEZ, false);
			this.playSound(SoundEvents.FOX_AMBIENT, 1.0F, 1.8F);
		} else if (this.llevaPez() && !this.isOrderedToSit() && this.tickCount % 20 == 0) {
			this.getNavigation().moveTo(dueno, 1.3);
		}
	}

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_PEZ, false);
	}

	public boolean llevaPez() { return this.entityData.get(DATA_PEZ); }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.2 : this.variante() == 2 ? 1.3 : this.variante() == 3 ? 0.85 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.isInWater() && !this.llevaPez() && !this.isBaby() && this.random.nextInt(this.isTame() ? 300 : 500) == 0) {
			this.entityData.set(DATA_PEZ, true);
			this.playSound(SoundEvents.FISHING_BOBBER_SPLASH, 0.6F, 1.4F);
			level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 0.4, this.getZ(), 12, 0.3, 0.1, 0.3, 0.1);
		}
		if (this.comiendo > 0) {
			if (--this.comiendo % 8 == 0) {
				this.playSound(SoundEvents.FOX_EAT, 0.6F, 1.5F);
				level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, Items.COD),
					this.getX(), this.getY() + 0.4, this.getZ(), 4, 0.1, 0.1, 0.1, 0.05);
			}
			if (this.comiendo == 0) {
				this.entityData.set(DATA_PEZ, false);
				this.heal(4.0F);
			}
		} else if (this.llevaPez() && !this.isTame() && this.onGround() && !this.isInWater() && this.random.nextInt(120) == 0) {
			this.comiendo = 50;
			this.getNavigation().stop();
			this.animacionEspecial(ESP_COMER);
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.comiendo > 0;
	}

	@Override
	public void die(final DamageSource source) {
		if (this.llevaPez() && this.level() instanceof ServerLevel sl) {
			this.spawnAtLocation(new ItemStack(Items.COD));
		}
		super.die(source);
	}

	@Override
	protected float objetivoValor(final int i) {
		boolean quieta = this.getDeltaMovement().horizontalDistanceSqr() < 0.0004;
		return switch (i) {
			case 1 -> this.isInWater() && quieta ? 1.0F : 0.0F;   // flota boca arriba
			case 2 -> this.isInWater() ? 1.0F : 0.0F;             // nadando
			case 3 -> this.llevaPez() ? 1.0F : 0.0F;
			default -> 0.0F;
		};
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, LIMPIARSE = 2, RASCARSE = 3, REVOLCARSE = 4, OLFATEAR = 5, SALTITOS = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(ERGUIRSE, 110);
		} else if (dado >= 18 && dado < 36 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(LIMPIARSE, 110);
		} else if (dado >= 36 && dado < 52 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 52 && dado < 64 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(REVOLCARSE, 110);
		} else if (dado >= 64 && dado < 86 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado >= 86 && dado < 100 && this.onGround() && !this.isInWater()) {
			this.empezarAccion(SALTITOS, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 62 ? 1 : dado < 80 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.COD) || s.is(Items.SALMON);
	}

	// guarda si estaba comiéndose un pez (al volver a entrar al mundo sigue con él)
	@Override
	protected void guardarPropio(final net.minecraft.world.level.storage.ValueOutput out) {
		out.putBoolean("lleva_pez", this.llevaPez());
		out.putInt("comiendo", this.comiendo);
	}

	@Override
	protected void leerPropio(final net.minecraft.world.level.storage.ValueInput in) {
		this.entityData.set(DATA_PEZ, in.getBooleanOr("lleva_pez", false));
		this.comiendo = in.getIntOr("comiendo", 0);
	}
}
