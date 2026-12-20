package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Manta raya gigante: planea bajo el agua batiendo despacio sus enormes aletas, filtrando plancton.
 * Pacífica y curiosa. De vez en cuando toma impulso y salta fuera del agua cayendo de panza con un gran chapuzón.
 */
public class MantaRaya extends AnimalBase {
	public static final int ESP_SALTO = 0;
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.DOLPHIN_HURT, SoundEvents.DOLPHIN_DEATH, null, 0.6F, 0.0F);
	private int salto;

	public MantaRaya(final EntityType<? extends MantaRaya> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.9);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 0 ? 1.15 : this.variante() == 1 ? 0.95 : this.variante() == 2 ? 1.05 : 0.6;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.salto > 0) {
			this.salto--;
			if (this.salto == 1 && this.isInWater()) {   // chapuzón al caer
				level.sendParticles(ParticleTypes.SPLASH, this.getX(), this.getY() + 0.5, this.getZ(), 40, 1.0, 0.2, 1.0, 0.2);
				this.playSound(SoundEvents.GENERIC_SPLASH, 1.5F, 0.6F);
			}
		} else if (this.isInWater() && this.random.nextInt(900) == 0
				&& level.getBlockState(this.blockPosition().above()).isAir() == false
				&& level.getBlockState(this.blockPosition().above(3)).isAir()) {
			this.setDeltaMovement(this.getLookAngle().x * 0.6, 1.1, this.getLookAngle().z * 0.6);
			this.salto = 40;
			this.animacionEspecial(ESP_SALTO);
		}
		if (this.tickCount % 40 == 0 && this.isInWater()) {   // filtra plancton
			level.sendParticles(ParticleTypes.BUBBLE, this.getX(), this.getY() + 0.3, this.getZ(), 3, 0.6, 0.1, 0.6, 0.02);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.salto > 0 ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int PLANEAR = 1, ALETEO_RAPIDO = 2, VOLTERETA = 3, ALIMENTARSE = 4, ONDULAR_COLA = 5, CURIOSEAR = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26 && this.getTarget() == null) {
			this.empezarAccion(PLANEAR, 150);
		} else if (dado >= 26 && dado < 42 && this.getTarget() == null) {
			this.empezarAccion(ALETEO_RAPIDO, 90);
		} else if (dado >= 42 && dado < 52 && this.isInWater()) {
			this.empezarAccion(VOLTERETA, 100);
		} else if (dado >= 52 && dado < 72 && this.getTarget() == null) {
			this.empezarAccion(ALIMENTARSE, 130);
		} else if (dado >= 72 && dado < 90 && this.getTarget() == null) {
			this.empezarAccion(ONDULAR_COLA, 110);
		} else if (dado >= 90 && dado < 108 && this.getTarget() == null) {
			this.empezarAccion(CURIOSEAR, 120);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 70 ? 1 : dado < 88 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return false;
	}
}
