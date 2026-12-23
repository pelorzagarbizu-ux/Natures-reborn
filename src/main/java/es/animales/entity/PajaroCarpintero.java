package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.TroncoGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;

/**
 * Pájaro carpintero: se agarra al tronco y lo taladra a cabezazos para sacar gusanos.
 */
public class PajaroCarpintero extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 1.3F, 0.03F);
	public static final int ALISARSE = 1, CHILLAR = 2, PICOTEAR = 3, ESTIRAR_ALA = 4, SALTITOS = 5;

	public PajaroCarpintero(final EntityType<? extends PajaroCarpintero> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.5).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return !this.subidoAlDueno(); }

	@Override
	protected float objetivoValor(final int i) {
		boolean suelto = !this.onGround() && !this.subidoAlDueno() && !this.isInSittingPose() && !this.agarrado() && !this.isInWater();
		return i == 1 && suelto || i == 2 && this.agarrado() ? 1.0F : 0.0F;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new TroncoGoal(this, 6, 160, 0));
	}

	/** Para las pruebas: que busque tronco ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new TroncoGoal(this, 3, 1, 0)); }

	/** Dos ráfagas de taladro y un rato escuchando, una y otra vez. */
	@Override
	public void enTronco(final ServerLevel level, final int ticks) {
		int u = ticks % 64;
		if (u < 10 || u > 34) {
			return;
		}
		if (u % 2 == 0) {
			this.playSound(SoundEvents.WOOD_HIT, 0.5F, 1.5F + this.random.nextFloat() * 0.15F);
		}
		BlockPos p = this.blockPosition().relative(this.getDirection());
		BlockState tronco = level.getBlockState(p);
		if (!tronco.isAir() && u % 6 == 0) {
			Vec3 d = this.getLookAngle();
			level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, tronco), this.getX() + d.x * 0.3, this.getY() + 0.3, this.getZ() + d.z * 0.3, 3, 0.05, 0.05, 0.05, 0.02);
		}
		if (u == 34 && this.random.nextInt(24) == 0) {
			this.spawnAtLocation(level, new ItemStack(ModItems.GUSANO));   // se le escapa uno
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
			this.empezarAccion(ALISARSE, 100);
		} else if (dado < 46) {
			this.empezarAccion(CHILLAR, 66);
		} else if (dado < 66) {
			this.empezarAccion(PICOTEAR, 80);
		} else if (dado < 82) {
			this.empezarAccion(ESTIRAR_ALA, 70);
		} else {
			this.empezarAccion(SALTITOS, 62);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CHILLAR && pasados == 6) {
			this.llamar("grito", 0.8F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 70 ? 1 : dado < 93 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.9; case 2 -> 0.95; case 3 -> 1.05; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO);
	}
}
