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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;

/**
 * Luciérnaga: de día duerme en la hierba. De noche se encienden todas a la vez, como si alguien contara.
 */
public class Luciernaga extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.AZALEA_LEAVES_HIT, SoundEvents.AZALEA_LEAVES_BREAK, null, 1.9F, 0.0F);
	public static final int LUCIR_FAROL = 1, LIMPIAR_ANTENA = 2, ABRIR_ELITROS = 3, COMER = 4, ESTIRAR_PATAS = 5, DORMIR = 6;

	public Luciernaga(final EntityType<? extends Luciernaga> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 3.0).add(Attributes.MOVEMENT_SPEED, 0.12).add(Attributes.FLYING_SPEED, 0.3).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	/** Encendida: de noche o donde no llega la luz. El parpadeo va con la hora del mundo, por eso coinciden todas. */
	public boolean encendida() { return !this.isInWater() && (!this.level().isBrightOutside() || this.level().getMaxLocalRawBrightness(this.blockPosition()) < 5); }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.posado() && !this.isInWater() || i == 2 && this.encendida() ? 1.0F : 0.0F;
	}

	private static boolean hierba(final Level nivel, final BlockPos p) {
		BlockState b = nivel.getBlockState(p);
		return b.is(Blocks.SHORT_GRASS) || b.is(Blocks.FERN) || b.is(BlockTags.SMALL_FLOWERS) || b.is(BlockTags.LEAVES);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new PosarseGoal(this, 30, false, (l, p) -> l.isBrightOutside() && hierba(l, p)));
		this.goalSelector.addGoal(4, new PosarseGoal(this, 500, true, (l, p) -> hierba(l, p)));
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(LUCIR_FAROL, 100);
		} else if (dado < 44) {
			this.empezarAccion(LIMPIAR_ANTENA, 100);
		} else if (dado < 60) {
			this.empezarAccion(ABRIR_ELITROS, 90);
		} else if (dado < 74) {
			this.empezarAccion(COMER, 110);
		} else if (dado < 88) {
			this.empezarAccion(ESTIRAR_PATAS, 110);
		} else {
			this.empezarAccion(DORMIR, 170);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == LUCIR_FAROL && pasados == 20 && this.encendida()) {
			level.sendParticles(ParticleTypes.GLOW, this.getX(), this.getY() + 0.2, this.getZ(), 5, 0.15, 0.15, 0.15, 0.02);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.1; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (!this.onGround() && !this.posado() && !this.isInWater() && this.tickCount % 9 == 0) {   // va a la deriva
			this.setDeltaMovement(this.getDeltaMovement().add((this.random.nextDouble() - 0.5) * 0.05, (this.random.nextDouble() - 0.45) * 0.05, (this.random.nextDouble() - 0.5) * 0.05));
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SUGAR) || s.is(Items.GLOW_BERRIES);
	}
}
