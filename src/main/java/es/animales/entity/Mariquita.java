package es.animales.entity;

import es.animales.entity.ai.PosarseGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.storage.ValueInput;
import org.jspecify.annotations.Nullable;

/**
 * Mariquita: vigila los cultivos planta por planta. Donde ella se posa, crecen antes.
 */
public class Mariquita extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.AZALEA_LEAVES_HIT, SoundEvents.AZALEA_LEAVES_BREAK, null, 2.0F, 0.0F);
	public static final int OTEAR = 1, LIMPIAR_ANTENA = 2, ABRIR_ELITROS = 3, COMER_PULGONES = 4, ESTIRAR_PATAS = 5, DORMIR = 6;
	public static final int ESP_MUERTA = 0;
	private int muerta;

	public Mariquita(final EntityType<? extends Mariquita> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 4.0).add(Attributes.MOVEMENT_SPEED, 0.12).add(Attributes.FLYING_SPEED, 0.35).add(Attributes.ARMOR, 8.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && !this.onGround() && !this.posado() && !this.isInWater() ? 1.0F : 0.0F; }

	private static boolean cultivo(final Level nivel, final BlockPos p) { return nivel.getBlockState(p).getBlock() instanceof CropBlock; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new PosarseGoal(this, 80, false, Mariquita::cultivo));
		this.goalSelector.addGoal(5, new PosarseGoal(this, 200, true, (l, p) -> l.getBlockState(p).is(BlockTags.SMALL_FLOWERS) || l.getBlockState(p).is(Blocks.SHORT_GRASS)));
	}

	/** Para las pruebas: que busque cultivo ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new PosarseGoal(this, 1, false, Mariquita::cultivo)); }

	/** Limpia la planta de pulgones y la planta lo nota. */
	@Override
	public void enFlor(final ServerLevel level, final @Nullable BlockPos planta, final int ticks) {
		if (planta == null || !(level.getBlockState(planta).getBlock() instanceof CropBlock c)) {
			return;
		}
		if (ticks == 16) {
			this.empezarAccion(COMER_PULGONES, 110);
		}
		if (ticks == 130 && !c.isMaxAge(level.getBlockState(planta))) {
			level.setBlockAndUpdate(planta, c.getStateForAge(c.getAge(level.getBlockState(planta)) + 1));
			level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 0.1, this.getZ(), 5, 0.3, 0.15, 0.3, 0);
		}
	}

	public boolean fingiendo() { return this.muerta > 0; }
	@Override public boolean isImmobile() { return super.isImmobile() || this.fingiendo(); }

	public void hacerseLaMuerta() {
		this.terminarAccion();
		this.getNavigation().stop();
		this.muerta = 100;
		this.animacionEspecial(ESP_MUERTA);
	}

	/** Va aquí porque, mientras finge, la cabeza no manda. */
	@Override
	public void tick() {
		super.tick();
		if (this.muerta > 0 && this.level() instanceof ServerLevel) {
			this.muerta--;
		}
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive() && this.onGround() && !this.fingiendo() && source.getEntity() != null) {
			this.hacerseLaMuerta();
		}
		return golpe;
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(OTEAR, 90);
		} else if (dado < 44) {
			this.empezarAccion(LIMPIAR_ANTENA, 100);
		} else if (dado < 62) {
			this.empezarAccion(ABRIR_ELITROS, 90);
		} else if (dado < 76) {
			this.empezarAccion(COMER_PULGONES, 110);
		} else if (dado < 88) {
			this.empezarAccion(ESTIRAR_PATAS, 110);
		} else {
			this.empezarAccion(DORMIR, 170);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ABRIR_ELITROS && pasados == 18) {
			this.playSound(SoundEvents.BEE_LOOP, 0.15F, 1.6F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 56 ? 0 : dado < 78 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.1; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (!this.onGround() && !this.posado() && !this.isInWater() && this.tickCount % 8 == 0) {
			this.setDeltaMovement(this.getDeltaMovement().add((this.random.nextDouble() - 0.5) * 0.06, (this.random.nextDouble() - 0.45) * 0.06, (this.random.nextDouble() - 0.5) * 0.06));
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SUGAR) || s.is(Items.DANDELION);
	}
}
