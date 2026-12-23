package es.animales.entity;

import es.animales.entity.ai.PosarseGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import org.jspecify.annotations.Nullable;

/**
 * Mariposa: va de flor en flor, poliniza alguna y, si te quedas muy quieto, se te posa en la cabeza.
 */
public class Mariposa extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.AZALEA_LEAVES_HIT, SoundEvents.AZALEA_LEAVES_BREAK, null, 1.8F, 0.0F);
	public static final int LUCIR_ALAS = 1, BEBER = 2, LIMPIAR_ANTENA = 3, TOMAR_EL_SOL = 4, TIRITAR = 5, DORMIR = 6;

	public Mariposa(final EntityType<? extends Mariposa> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 2.0).add(Attributes.MOVEMENT_SPEED, 0.12).add(Attributes.FLYING_SPEED, 0.35).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.posado() && !this.isInWater() ? 1.0F : 0.0F;
	}

	private static boolean flor(final Level nivel, final BlockPos p) { return nivel.getBlockState(p).is(BlockTags.SMALL_FLOWERS); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new PosarseGoal(this, 60, true, Mariposa::flor));
	}

	/** Para las pruebas: que busque flor ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new PosarseGoal(this, 1, false, Mariposa::flor)); }

	/** Bebe un poco y a veces brota otra flor igual al lado. */
	@Override
	public void enFlor(final ServerLevel level, final @Nullable BlockPos flor, final int ticks) {
		if (flor == null) {
			return;
		}
		if (ticks == 16) {
			this.empezarAccion(BEBER, 110);
		}
		if (ticks == 130) {
			level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.1, this.getZ(), 3, 0.25, 0.1, 0.25, 0);
			BlockPos p = flor.offset(this.random.nextInt(5) - 2, 0, this.random.nextInt(5) - 2);
			BlockState f = level.getBlockState(flor);
			if (this.random.nextInt(8) == 0 && level.getBlockState(p).isAir() && f.canSurvive(level, p)) {
				level.setBlockAndUpdate(p, f);
			}
		}
	}

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(LUCIR_ALAS, 120);
		} else if (dado < 36) {
			this.empezarAccion(BEBER, 110);
		} else if (dado < 56) {
			this.empezarAccion(LIMPIAR_ANTENA, 100);
		} else if (dado < 74) {
			this.empezarAccion(TOMAR_EL_SOL, 160);
		} else if (dado < 86) {
			this.empezarAccion(TIRITAR, 64);
		} else {
			this.empezarAccion(DORMIR, 170);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 66 ? 1 : dado < 88 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.15; case 2 -> 1.1; case 3 -> 0.8; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (!this.onGround() && !this.posado() && this.tickCount % 7 == 0) {   // revolotea: nunca va en línea recta
			this.setDeltaMovement(this.getDeltaMovement().add((this.random.nextDouble() - 0.5) * 0.09, (this.random.nextDouble() - 0.42) * 0.09, (this.random.nextDouble() - 0.5) * 0.09));
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.DANDELION) || s.is(Items.POPPY) || s.is(Items.SUGAR);
	}
}
