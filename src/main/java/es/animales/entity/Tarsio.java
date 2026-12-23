package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.TroncoGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;

/**
 * Tarsio: del tamaño de un puño y con cada ojo tan grande como su cerebro. De noche va saltando de tronco en tronco.
 */
public class Tarsio extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.BAT_AMBIENT, SoundEvents.BAT_HURT, SoundEvents.BAT_DEATH, null, 0.8F, 0.03F);
	public static final int GIRAR_CABEZA = 1, CAZAR_BICHO = 2, LAVARSE = 3, MOVER_OREJAS = 4, RASCARSE = 5, DORMITAR = 6;

	public Tarsio(final EntityType<? extends Tarsio> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.28);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.8; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new TroncoGoal(this, 4, 120, 6));
	}

	/** Para las pruebas: que busque tronco ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new TroncoGoal(this, 3, 1, 0)); }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.agarrado() || i == 2 && this.saltando() ? 1.0F : 0.0F;
	}

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	@Override
	public boolean causeFallDamage(final double fallDistance, final float multiplier, final DamageSource source) { return false; }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28) {
			this.empezarAccion(GIRAR_CABEZA, 112);
		} else if (dado < 52) {
			this.empezarAccion(CAZAR_BICHO, 78);
		} else if (dado < 66) {
			this.empezarAccion(LAVARSE, 108);
		} else if (dado < 78) {
			this.empezarAccion(MOVER_OREJAS, 80);
		} else if (dado < 88) {
			this.empezarAccion(RASCARSE, 100);
		} else {
			this.empezarAccion(DORMITAR, 144);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CAZAR_BICHO && pasados == 14) {
			this.playSound(SoundEvents.FROG_EAT, 0.3F, 1.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.95; case 2 -> 1.05; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(Items.SPIDER_EYE);
	}
}
