package es.animales.entity;

import es.animales.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Musaraña elefante: tiene su red de senderos y se los recorre a toda velocidad, con la trompa siempre buscando algo.
 */
public class MusaranaElefante extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RABBIT_AMBIENT, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH, null, 1.7F, 0.02F);
	public static final int RASTREAR_CON_LA_TROMPA = 1, ASEARSE = 2, TAMBORILEAR = 3, BARRER_SENDA = 4, RASCARSE = 5, ALERTA = 6;
	private int salto, carrera, esperaCarrera = 60;

	public MusaranaElefante(final EntityType<? extends MusaranaElefante> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 5.0).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.SAFE_FALL_DISTANCE, 8.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 2.2; }

	public boolean corriendo() { return this.carrera > 0; }

	/** Sin venir a cuento: pone el turbo y cruza el claro. */
	public void echarACorrer() {
		this.terminarAccion();
		this.carrera = 70;
		this.esperaCarrera = 200 + this.random.nextInt(400);
	}

	@Override
	protected float objetivoValor(final int i) { return i == 1 && !this.onGround() && !this.isInWater() && this.salto > 0 ? 1.0F : 0.0F; }

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28) {
			this.empezarAccion(RASTREAR_CON_LA_TROMPA, 100);
		} else if (dado < 44) {
			this.empezarAccion(ASEARSE, 68);
		} else if (dado < 60) {
			this.empezarAccion(TAMBORILEAR, 66);
		} else if (dado < 78) {
			this.empezarAccion(BARRER_SENDA, 90);
		} else if (dado < 88) {
			this.empezarAccion(RASCARSE, 100);
		} else {
			this.empezarAccion(ALERTA, 74);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == TAMBORILEAR && (pasados > 6 && pasados < 26 || pasados > 34 && pasados < 54) && pasados % 4 == 0) {
			this.playSound(SoundEvents.WOOD_HIT, 0.25F, 1.7F);
		}
		if (accion == BARRER_SENDA && pasados % 15 == 8) {
				BlockState suelo = level.getBlockState(this.blockPosition().below());
				if (!suelo.isAir()) {
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.3, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.3, 8, 0.2, 0.05, 0.2, 0.05);
				}
			BlockPos p = this.blockPosition();
			BlockState hoja = level.getBlockState(p);   // aparta la hojarasca de su senda
			if (pasados == 68 && Util.griefing(level) && (hoja.is(Blocks.LEAF_LITTER) || hoja.is(Blocks.SHORT_DRY_GRASS))) {
				level.destroyBlock(p, false, this);
			}
		}
		if (accion == RASTREAR_CON_LA_TROMPA && pasados == 80) {
			this.heal(1.0F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.92; case 3 -> 1.1; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaCarrera > 0) {
			this.esperaCarrera--;
		} else if (this.accion() == 0 && this.onGround() && !this.isInWater()) {
			this.echarACorrer();
		}
		if (this.carrera > 0) {
			this.carrera--;
			if (this.getNavigation().isDone()) {
				Vec3 p = DefaultRandomPos.getPos(this, 10, 4);
				if (p != null) {
					this.getNavigation().moveTo(p.x, p.y, p.z, 2.1);
				}
			}
		}
		if (this.salto > 0) {
			this.salto--;
		}
		if (this.salto == 0 && this.onGround() && !this.isOrderedToSit() && !this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() > 0.012 && this.random.nextInt(6) == 0) {
			Vec3 m = this.getDeltaMovement().multiply(1, 0, 1);
			Vec3 d = m.normalize().scale(0.45);
			this.setDeltaMovement(d.x, 0.32, d.z);
			this.salto = 12;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GRILLO) || s.is(ModItems.GUSANO);
	}
}
