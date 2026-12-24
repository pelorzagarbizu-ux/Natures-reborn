package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.QuietoGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Tuátara: lleva aquí desde los dinosaurios y no piensa correr ahora. De día toma el sol; de noche, bichos.
 */
public class Tuatara extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.FROG_HURT, SoundEvents.FROG_DEATH, null, 0.5F, 0.0F);
	public static final int CABECEAR = 1, OTEAR = 2, BOSTEZAR = 3, RASCARSE = 4, MENEAR_COLA = 5, ESTIRARSE = 6;
	private int saciado = 400;
	private QuietoGoal siesta;

	public Tuatara(final EntityType<? extends Tuatara> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.1).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.ARMOR, 3.0).add(Attributes.FOLLOW_RANGE, 10.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** Para las pruebas: con el estómago vacío. */
	public void hambriento() { this.saciado = 0; }

	public boolean alSol() { return this.siesta != null && this.siesta.activo(); }

	@Override
	protected void objetivosPropios() {
		this.siesta = new QuietoGoal(this, 60, 1400, () -> this.level().isBrightOutside() && this.level().canSeeSky(this.blockPosition().above()));
		this.goalSelector.addGoal(4, this.siesta);
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 20, true, false,
			(e, l) -> !this.isBaby() && this.saciado <= 0 && (e instanceof GrilloCueva || e instanceof Tarantula || e instanceof HormigaCortahojas || e instanceof EscarabajoPelotero || e.getType() == EntityTypes.SILVERFISH)));
	}

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.alSol() ? 1.0F : 0.0F; }

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 6000 + this.random.nextInt(6000);
			this.heal(4.0F);
			this.playSound(SoundEvents.GENERIC_EAT.value(), 0.5F, 0.8F);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(CABECEAR, 110);
		} else if (dado < 40) {
			this.empezarAccion(OTEAR, 120);
		} else if (dado < 56) {
			this.empezarAccion(BOSTEZAR, 70);
		} else if (dado < 70) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado < 84) {
			this.empezarAccion(MENEAR_COLA, 100);
		} else {
			this.empezarAccion(ESTIRARSE, 110);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.95; case 2 -> 1.05; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.tickCount % 400 == 0) {   // a su edad se cura todo, pero despacio
			this.heal(1.0F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO) || s.is(Items.EGG);
	}
}
