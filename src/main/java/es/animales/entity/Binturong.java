package es.animales.entity;

import es.animales.entity.ai.RamaGoal;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;

/**
 * Binturong: duerme colgado de la cola y huele a palomitas de verdad. A las gallinas y los cerdos les vuelve locos.
 */
public class Binturong extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.6F, 0.05F);
	public static final int ERGUIRSE = 1, ASEARSE = 2, DEJAR_OLOR = 3, ROER = 4, RASCARSE = 5, SIESTA = 6;
	private int esperaOlor = 400;

	public Binturong(final EntityType<? extends Binturong> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.21).add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new RamaGoal(this, 1.66, 160));
	}

	/** Para las pruebas: que busque rama ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new RamaGoal(this, 1.66, 1)); }

	public boolean colgado() { return this.agarrado() && this.saltando(); }

	/** 1: colgado de la cola. 2: subiendo. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.colgado() || i == 2 && this.agarrado() && !this.saltando() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	/** El olor a palomitas atrae a quien tenga hambre. */
	public int perfumar(final ServerLevel level) {
		level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, Items.PUMPKIN_SEEDS), this.getX(), this.getY() + 0.6, this.getZ(), 6, 0.3, 0.2, 0.3, 0.04);
		this.playSound(SoundEvents.LAVA_POP, 0.35F, 1.8F);
		int atraidos = 0;
		for (Animal a : Util.cerca(this, Animal.class, 10)) {
			if (a instanceof net.minecraft.world.entity.animal.chicken.Chicken || a instanceof net.minecraft.world.entity.animal.pig.Pig || a instanceof net.minecraft.world.entity.animal.parrot.Parrot) {
				a.getNavigation().moveTo(this, 1.1);
				atraidos++;
			}
		}
		return atraidos;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ERGUIRSE, 96);
		} else if (dado < 36) {
			this.empezarAccion(ASEARSE, 68);
		} else if (dado < 60) {
			this.empezarAccion(DEJAR_OLOR, 98);
		} else if (dado < 78) {
			this.empezarAccion(ROER, 110);
		} else if (dado < 90) {
			this.empezarAccion(RASCARSE, 90);
		} else {
			this.empezarAccion(SIESTA, 206);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == DEJAR_OLOR && pasados % 30 == 20) {
			this.perfumar(level);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 74 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (--this.esperaOlor <= 0) {
			this.esperaOlor = 500 + this.random.nextInt(900);
			this.perfumar(level);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.APPLE) || s.is(Items.MELON_SLICE) || s.is(Items.GLOW_BERRIES);
	}
}
