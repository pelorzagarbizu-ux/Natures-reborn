package es.animales.entity;

import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.phys.Vec3;

/**
 * Jerbo: bota por el desierto como una pelota de goma y de noche escarba en la arena.
 */
public class Jerbo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RABBIT_AMBIENT, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH, null, 1.7F, 0.02F);
	public static final int GIRAR_OREJAS = 1, EXCAVAR = 2, ASEARSE = 3, BRINCOS = 4, ROER_SEMILLA = 5, DORMITAR = 6;
	private int salto;

	public Jerbo(final EntityType<? extends Jerbo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 4.0).add(Attributes.MOVEMENT_SPEED, 0.33).add(Attributes.SAFE_FALL_DISTANCE, 8.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 1.9; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && !this.onGround() && !this.isInWater() && this.salto > 0 ? 1.0F : 0.0F; }

	/** Lo que sale de la arena: semillas casi siempre, y de tarde en tarde algo mejor. */
	public ItemStack hallazgo() {
		int d = this.random.nextInt(100);
		return new ItemStack(d < 60 ? Items.WHEAT_SEEDS : d < 78 ? Items.BONE_MEAL : d < 90 ? Items.STICK : d < 98 ? Items.GOLD_NUGGET : Items.RABBIT_FOOT);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(GIRAR_OREJAS, 100);
		} else if (dado < 44) {
			this.empezarAccion(EXCAVAR, 104);
		} else if (dado < 62) {
			this.empezarAccion(ASEARSE, 102);
		} else if (dado < 76) {
			this.empezarAccion(BRINCOS, 66);
		} else if (dado < 90) {
			this.empezarAccion(ROER_SEMILLA, 100);
		} else {
			this.empezarAccion(DORMITAR, 168);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == EXCAVAR && pasados > 12 && pasados < 92 && pasados % 6 == 0) {
				BlockState suelo = level.getBlockState(this.blockPosition().below());
				if (!suelo.isAir()) {
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.1, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.1, 8, 0.2, 0.05, 0.2, 0.05);
				}
				this.playSound(SoundEvents.SAND_HIT, 0.3F, 1.4F);
			if (pasados == 90 && !level.isBrightOutside() && suelo.is(BlockTags.SAND) && this.random.nextInt(6) == 0) {
				this.spawnAtLocation(level, this.hallazgo());
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 0.9; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.salto > 0) {
			this.salto--;
		}
		if (this.salto == 0 && this.onGround() && !this.isOrderedToSit() && !this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() > 0.012 && this.random.nextInt(2) == 0) {
			Vec3 m = this.getDeltaMovement().multiply(1, 0, 1);
			Vec3 d = m.normalize().scale(0.5);
			this.setDeltaMovement(d.x, 0.4, d.z);
			this.salto = 9;
			double giro = (this.random.nextDouble() - 0.5) * 0.9;   // en zigzag, para que no lo pillen
			this.setDeltaMovement(d.x * Math.cos(giro) - d.z * Math.sin(giro), 0.4, d.x * Math.sin(giro) + d.z * Math.cos(giro));
		}
		if (!level.isBrightOutside() && this.accion() == 0 && this.tickCount % 200 == 0 && this.onGround() && this.getNavigation().isDone() && this.random.nextInt(3) == 0
				&& level.getBlockState(this.blockPosition().below()).is(BlockTags.SAND)) {
			this.empezarAccion(EXCAVAR, 104);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT_SEEDS) || s.is(Items.CACTUS_FLOWER);
	}
}
