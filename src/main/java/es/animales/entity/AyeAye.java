package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.TroncoGoal;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;

/**
 * Aye-aye: golpea los troncos con su dedo larguísimo, escucha y saca el gusano que hay dentro.
 */
public class AyeAye extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.4F, 0.04F);
	public static final int TAMBORILEAR = 1, ASEARSE = 2, HUSMEAR = 3, MOVER_OREJAS = 4, RASCARSE = 5, ERGUIRSE = 6;

	public AyeAye(final EntityType<? extends AyeAye> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 8.0).add(Attributes.MOVEMENT_SPEED, 0.23).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(5, new TroncoGoal(this, 5, 140, 0));
	}

	/** Para las pruebas: que busque tronco ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new TroncoGoal(this, 2, 1, 0)); }

	/** 1: agarrado al tronco, a lo suyo. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.agarrado() ? 1.0F : 0.0F; }

	/** Tamborilea, pega la oreja y mete el dedo: la animación dura 64 ticks y sigue el mismo reloj. */
	@Override
	public void enTronco(final ServerLevel level, final int ticks) {
		int u = ticks % 64;
		if (u >= 2 && u < 30 && u % 4 == 1) {
			this.playSound(SoundEvents.WOOD_HIT, 0.35F, 1.8F + this.random.nextFloat() * 0.15F);
		}
		if (u == 58) {
			Vec3 d = this.getLookAngle();
			BlockState tronco = level.getBlockState(this.blockPosition().relative(this.getDirection()));
			if (!tronco.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, tronco), this.getX() + d.x * 0.3, this.getY() + 0.5, this.getZ() + d.z * 0.3, 5, 0.05, 0.05, 0.05, 0.03);
			}
			if (this.random.nextInt(5) == 0) {   // lo encuentra: casi siempre se lo come
				this.playSound(SoundEvents.FOX_EAT, 0.5F, 1.4F);
				this.heal(2.0F);
				if (this.random.nextInt(4) == 0) {
					this.spawnAtLocation(level, new ItemStack(ModItems.GUSANO));
				}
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
		if (dado < 28) {
			this.empezarAccion(TAMBORILEAR, 104);
		} else if (dado < 48) {
			this.empezarAccion(ASEARSE, 68);
		} else if (dado < 66) {
			this.empezarAccion(HUSMEAR, 100);
		} else if (dado < 80) {
			this.empezarAccion(MOVER_OREJAS, 80);
		} else if (dado < 88) {
			this.empezarAccion(RASCARSE, 120);
		} else {
			this.empezarAccion(ERGUIRSE, 96);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == TAMBORILEAR && pasados % 4 == 1 && (pasados > 12 && pasados < 42 || pasados > 58 && pasados < 80)) {
			this.playSound(SoundEvents.WOOD_HIT, 0.2F, 1.9F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 93 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ModItems.GUSANO) || s.is(Items.COCOA_BEANS) || s.is(Items.EGG);
	}
}
