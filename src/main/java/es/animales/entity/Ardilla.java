package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Ardilla roja: pacífica y rapidísima. Se sienta a roer bellotas y sale disparada al menor susto. */
public class Ardilla extends AnimalBase {
	public static final int ESP_ROER = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_SNIFF, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH,
		null, 1.9F, 0.0F);

	public Ardilla(final EntityType<? extends Ardilla> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.33);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 2.1; }

	/** 1: saltando de árbol en árbol. 2: subiendo. 3: bajando cabeza abajo. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.saltando() || i == 2 && this.agarrado() && !this.bajando() || i == 3 && this.bajando() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final net.minecraft.world.level.storage.ValueInput in) { this.setNoGravity(false); }

	@Override
	public boolean causeFallDamage(final double fallDistance, final float multiplier, final net.minecraft.world.damagesource.DamageSource source) { return false; }

	/** Con una marta cerca, al árbol de cabeza; si no, solo de vez en cuando. */
	private int ganasDeTrepar() {
		for (Marta m : Util.cerca(this, Marta.class, 7)) {
			if (!m.isBaby()) {
				return 1;
			}
		}
		return 500;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new es.animales.entity.ai.TroncoGoal(this, 5, 6, this::ganasDeTrepar));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ROER, 60, 250, m -> true, m -> {
			if (m.tickCount % 6 == 0) {
				m.playSound(SoundEvents.FOX_EAT, 0.3F, 1.9F);
			}
		}));
	}

	@Override
	public int getAmbientSoundInterval() { return 160; }

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ERGUIRSE = 1, LIMPIARSE = 2, SACUDIR_COLA = 3, OLFATEAR = 4, RASCARSE = 5, ENROLLAR_COLA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20 && this.onGround() && this.getTarget() == null) {
			this.empezarAccion(ERGUIRSE, 110);
		} else if (dado >= 20 && dado < 38 && this.onGround() && this.getTarget() == null) {
			this.empezarAccion(LIMPIARSE, 100);
		} else if (dado >= 38 && dado < 56 && this.onGround() && this.getTarget() == null) {
			this.empezarAccion(SACUDIR_COLA, 90);
		} else if (dado >= 56 && dado < 78 && this.onGround() && this.getTarget() == null) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado >= 78 && dado < 92 && this.onGround() && this.getTarget() == null) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado >= 92 && dado < 104 && this.onGround() && this.getTarget() == null) {
			this.empezarAccion(ENROLLAR_COLA, 110);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 68 ? 1 : dado < 86 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.15 : this.variante() == 3 ? 1.05 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.BELLOTA) || s.is(Items.SWEET_BERRIES);
	}
}
