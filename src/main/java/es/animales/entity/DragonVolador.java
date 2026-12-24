package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.TroncoGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;

/**
 * Dragón volador: trepa a un tronco, abre las costillas y planea hasta el siguiente árbol.
 */
public class DragonVolador extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH, null, 1.8F, 0.02F);
	public static final int AGITAR_COLA = 1, SACAR_PAPADA = 2, OTEAR = 3, LUCIR_PLANOS = 4, ESTIRARSE = 5, TUMBARSE = 6;

	public DragonVolador(final EntityType<? extends DragonVolador> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.26).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** 1: planeando. 2: subiendo. 3: bajando de cabeza. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.saltando() || i == 2 && this.agarrado() && !this.bajando() || i == 3 && this.bajando() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new TroncoGoal(this, 8, 5, () -> 90).planeando(12));
	}

	/** Para las pruebas: que trepe ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new TroncoGoal(this, 2, 3, () -> 1).planeando(7)); }

	/** Agarrado a la corteza se zampa algún bicho. */
	@Override
	public void enTronco(final ServerLevel level, final int ticks) {
		if (ticks == 40 && this.random.nextInt(3) == 0) {
			this.playSound(SoundEvents.FOX_EAT, 0.25F, 1.9F);
			this.heal(1.0F);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 14) {
			this.empezarAccion(AGITAR_COLA, 100);
		} else if (dado < 38) {
			this.empezarAccion(SACAR_PAPADA, 100);
		} else if (dado < 56) {
			this.empezarAccion(OTEAR, 110);
		} else if (dado < 80) {
			this.empezarAccion(LUCIR_PLANOS, 98);
		} else if (dado < 90) {
			this.empezarAccion(ESTIRARSE, 110);
		} else {
			this.empezarAccion(TUMBARSE, 200);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
