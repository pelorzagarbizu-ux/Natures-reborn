package es.animales.entity;

import es.animales.entity.ai.TroncoGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;

/**
 * Fosa: el mayor cazador de su selva. Sube a los árboles como si nada y baja cabeza abajo.
 */
public class Fosa extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.7F, 0.04F);
	public static final int HUSMEAR = 1, OTEAR = 2, ACICALARSE = 3, AFILAR_LAS_UNAS = 4, TUMBARSE = 5, RASCARSE = 6;
	private int saciado = 1200;

	public Fosa(final EntityType<? extends Fosa> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.29).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.2).add(Attributes.FOLLOW_RANGE, 18.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new TroncoGoal(this, 6, 200, 0));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 30, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && (e instanceof Lemur || e instanceof AyeAye || e instanceof RataMonte || e instanceof Rabbit || e instanceof net.minecraft.world.entity.animal.chicken.Chicken)));
	}

	/** Para las pruebas: que busque tronco ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new TroncoGoal(this, 2, 1, 0)); }
	/** Para las pruebas: con hambre. */
	public void hambriento() { this.saciado = 0; }

	/** 2: sube pegada al tronco. 3: baja cabeza abajo. */
	@Override
	protected float objetivoValor(final int i) { return i == 2 && this.agarrado() && !this.bajando() || i == 3 && this.bajando() ? 1.0F : 0.0F; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 4800 + this.random.nextInt(4800);
			this.heal(5.0F);
		}
	}

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(HUSMEAR, 90);
		} else if (dado < 40) {
			this.empezarAccion(OTEAR, 94);
		} else if (dado < 58) {
			this.empezarAccion(ACICALARSE, 110);
		} else if (dado < 72) {
			this.empezarAccion(AFILAR_LAS_UNAS, 92);
		} else if (dado < 88) {
			this.empezarAccion(TUMBARSE, 204);
		} else {
			this.empezarAccion(RASCARSE, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == AFILAR_LAS_UNAS && pasados > 14 && pasados < 76 && pasados % 13 == 0) {
			this.playSound(SoundEvents.WOOD_HIT, 0.25F, 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.97; case 2 -> 1.06; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.CHICKEN) || s.is(Items.RABBIT);
	}
}
