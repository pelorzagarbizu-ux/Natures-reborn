package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Kakapo: el loro más gordo del mundo. No vuela, cae en paracaídas, y por las noches hace «bum» para llamar a los demás.
 */
public class Kakapo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.5F, 0.04F);
	public static final int ROER_RAICES = 1, ALISARSE = 2, SACUDIRSE = 3, TROTAR = 4, MIRARTE_DEL_REVES = 5, BUM = 6;

	public Kakapo(final EntityType<? extends Kakapo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.19).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.SWEET_BERRIES) || s.is(Items.APPLE); }

	/** De día duerme, salvo si es de alguien, le han pegado o anda enamorado. */
	public boolean durmiendo() {
		return Util.esDeDia(this.level()) && !this.isTame() && this.onGround() && !this.isInWater() && this.getLastHurtByMob() == null && !this.isInLove() && this.tickCount > 60;
	}

	@Override public boolean isImmobile() { return super.isImmobile() || this.durmiendo(); }

	/** 1: cayendo con las alas abiertas. 2: dormido. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && !this.onGround() && !this.isInWater() && this.getDeltaMovement().y < -0.1 ? 1.0F : i == 2 && this.durmiendo() ? 1.0F : 0.0F; }

	@Override
	public void tick() {
		super.tick();
		if (!this.onGround() && !this.isInWater() && this.getDeltaMovement().y < -0.16) {
			this.setDeltaMovement(this.getDeltaMovement().multiply(1.0, 0.7, 1.0));   // más piedra que pájaro, pero frena
		}
	}

	/** Se oye a lo lejos, y los otros kakapos vienen a ver. */
	public int bum(final ServerLevel level) {
		this.llamar("bajo", 1.6F);
		level.sendParticles(ParticleTypes.NOTE, this.getX(), this.getY() + 0.9, this.getZ(), 1, 0.2, 0.1, 0.2, 0.1);
		int vienen = 0;
		for (Kakapo k : Util.cerca(this, Kakapo.class, 32)) {
			if (k != this && !k.durmiendo() && !k.isOrderedToSit() && k.accion() == 0) {
				k.getNavigation().moveTo(this, 1.2);
				vienen++;
			}
		}
		return vienen;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		if (this.durmiendo()) {
			return;
		}
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(ROER_RAICES, 100);
		} else if (dado < 40) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 52) {
			this.empezarAccion(SACUDIRSE, 50);
		} else if (dado < 66) {
			this.empezarAccion(TROTAR, 66);
		} else if (dado < 80) {
			this.empezarAccion(MIRARTE_DEL_REVES, 94);
		} else if (!level.isBrightOutside()) {
			this.empezarAccion(BUM, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BUM && (pasados == 24 || pasados == 48 || pasados == 72)) {
			this.bum(level);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.0; case 3 -> 0.96; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SWEET_BERRIES) || s.is(Items.APPLE) || s.is(Items.WHEAT_SEEDS);
	}
}
