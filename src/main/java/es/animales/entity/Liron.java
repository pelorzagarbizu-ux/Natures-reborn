package es.animales.entity;

import es.animales.ModItems;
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
import net.minecraft.world.phys.Vec3;

/**
 * Lirón: duerme todo el día hecho una bola y ronca. De noche corretea y se atiborra de bellotas. Domesticado, viaja en el hombro.
 */
public class Liron extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH, null, 1.5F, 0.02F);
	public static final int OTEAR = 1, LAVARSE_LA_CARA = 2, MENEAR_COLA = 3, ROER = 4, RASCARSE = 5, BOSTEZAR = 6;

	public Liron(final EntityType<? extends Liron> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(ModItems.BELLOTA) || s.is(Items.APPLE); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0.4, 1.38, 0); }
	@Override protected double velocidadHuida() { return 1.9; }

	/** De día, frito. Un golpe, la comida o su dueño lo despiertan. */
	public boolean durmiendo() {
		return Util.esDeDia(this.level()) && !this.isTame() && this.onGround() && !this.isInWater() && this.getLastHurtByMob() == null && !this.isInLove() && this.tickCount > 60;
	}

	@Override public boolean isImmobile() { return super.isImmobile() || this.durmiendo(); }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.durmiendo() ? 1.0F : 0.0F; }

	/** Dormido la IA está parada: los ronquidos van aquí, al ritmo de la respiración. */
	@Override
	public void tick() {
		super.tick();
		if (this.level() instanceof ServerLevel sl && this.isAlive() && !this.isNoAi() && this.durmiendo()) {
			this.terminarAccion();
			if (this.tickCount % 160 == 0) {
				this.playSound(SoundEvents.FOX_SLEEP, 0.5F, 1.7F);
				sl.sendParticles(ParticleTypes.POOF, this.getX() + this.getLookAngle().x * 0.25, this.getY() + 0.3, this.getZ() + this.getLookAngle().z * 0.25, 1, 0, 0.02, 0, 0.005);
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		if (this.durmiendo()) {
			return;
		}
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(OTEAR, 96);
		} else if (dado < 38) {
			this.empezarAccion(LAVARSE_LA_CARA, 68);
		} else if (dado < 52) {
			this.empezarAccion(MENEAR_COLA, 90);
		} else if (dado < 76) {
			this.empezarAccion(ROER, 100);
		} else if (dado < 86) {
			this.empezarAccion(RASCARSE, 100);
		} else {
			this.empezarAccion(BOSTEZAR, 62);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ROER && pasados % 10 == 5) {
			this.playSound(SoundEvents.FOX_EAT, 0.25F, 1.9F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.BELLOTA) || s.is(Items.SWEET_BERRIES) || s.is(Items.APPLE);
	}
}
