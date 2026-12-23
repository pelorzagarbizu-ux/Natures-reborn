package es.animales.entity;

import net.minecraft.core.BlockPos;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Quetzal: arrastra una cola el doble de larga que él. Se alimenta de bayas y planta las semillas por donde pasa.
 */
public class Quetzal extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.8F, 0.03F);
	public static final int PICOTEAR = 1, ASEARSE = 2, LANZAR_BAYA = 3, ESTIRAR_ALA = 4, DORMIR = 5, LUCIR_COLA = 6;

	public Quetzal(final EntityType<? extends Quetzal> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.18).add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() ? 1.0F : 0.0F;
	}

	/** Semillas que caen al pasar: a veces prende un arbolito de selva. */
	public boolean sembrar(final ServerLevel level) {
		BlockPos p = this.blockPosition();
		BlockState brote = Blocks.JUNGLE_SAPLING.defaultBlockState();
		if (!level.getBlockState(p).isAir() || !brote.canSurvive(level, p)) {
			return false;
		}
		level.setBlockAndUpdate(p, brote);
		level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.3, this.getZ(), 6, 0.3, 0.3, 0.3, 0);
		return true;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(PICOTEAR, 90);
		} else if (dado < 40) {
			this.empezarAccion(ASEARSE, 110);
		} else if (dado < 58) {
			this.empezarAccion(LANZAR_BAYA, 60);
		} else if (dado < 70) {
			this.empezarAccion(ESTIRAR_ALA, 70);
		} else if (dado < 80) {
			this.empezarAccion(DORMIR, 188);
		} else {
			this.empezarAccion(LUCIR_COLA, 122);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == LANZAR_BAYA && pasados == 40 && this.random.nextInt(30) == 0 && Util.griefing(level)) {
			this.sembrar(level);
		}
		if (accion == LUCIR_COLA && pasados == 20) {
			this.llamar("grito", 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 74 ? 1 : dado < 91 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.92; case 2 -> 1.0; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SWEET_BERRIES) || s.is(Items.GLOW_BERRIES);
	}
}
