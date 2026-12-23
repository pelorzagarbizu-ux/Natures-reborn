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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Chinchilla: salta muchísimo para lo que mide y se baña en polvo para tener el pelo perfecto.
 */
public class Chinchilla extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RABBIT_AMBIENT, SoundEvents.RABBIT_HURT, SoundEvents.RABBIT_DEATH, null, 1.4F, 0.03F);
	public static final int BANO_DE_POLVO = 1, LAVARSE_LA_CARA = 2, ROER = 3, RASCARSE = 4, OTEAR = 5, SIESTA = 6;
	private int salto;

	public Chinchilla(final EntityType<? extends Chinchilla> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 6.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.SAFE_FALL_DISTANCE, 8.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override public boolean domesticable() { return true; }
	@Override public boolean comidaDomesticar(final ItemStack s) { return s.is(Items.WHEAT) || s.is(Items.DANDELION); }
	@Override public boolean seSubeAlDueno() { return true; }
	@Override protected Vec3 posicionEnDueno() { return new Vec3(0.4, 1.38, 0); }
	@Override protected double velocidadHuida() { return 1.9; }

	/** En pleno salto. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && !this.onGround() && !this.isInWater() && !this.subidoAlDueno() && this.salto > 0 ? 1.0F : 0.0F; }

	/** Arena, grava, tierra seca, ceniza... */
	private boolean polvo() {
		BlockState b = this.level().getBlockState(this.blockPosition().below());
		return b.is(BlockTags.SAND) || b.is(Blocks.GRAVEL) || b.is(Blocks.COARSE_DIRT) || b.is(BlockTags.TERRACOTTA) || b.is(Blocks.TUFF);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28) {
			this.empezarAccion(BANO_DE_POLVO, 96);
		} else if (dado < 46) {
			this.empezarAccion(LAVARSE_LA_CARA, 68);
		} else if (dado < 64) {
			this.empezarAccion(ROER, 100);
		} else if (dado < 76) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado < 90) {
			this.empezarAccion(OTEAR, 96);
		} else {
			this.empezarAccion(SIESTA, 206);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BANO_DE_POLVO && pasados > 8 && pasados < 84 && pasados % 5 == 0) {
			BlockState suelo = level.getBlockState(this.blockPosition().below());
			if (!suelo.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX(), this.getY() + 0.15, this.getZ(), 7, 0.25, 0.1, 0.25, 0.06);
			}
			if (pasados % 15 == 0) {
				this.playSound(SoundEvents.SAND_STEP, 0.3F, 1.5F);
			}
			if (pasados == 80 && this.polvo()) {   // con buen polvo, como nueva
				this.heal(2.0F);
				this.removeAllEffects();
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 70 ? 1 : dado < 88 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.salto > 0) {
			this.salto--;
		}
		if (this.salto == 0 && this.onGround() && !this.isOrderedToSit() && !this.isInWater() && this.getDeltaMovement().horizontalDistanceSqr() > 0.0012 && this.random.nextInt(26) == 0) {
			Vec3 m = this.getDeltaMovement().multiply(1, 0, 1);
			Vec3 d = m.normalize().scale(0.42);
			this.setDeltaMovement(d.x, 0.62, d.z);
			this.salto = 24;
			this.playSound(SoundEvents.RABBIT_JUMP, 0.4F, 1.3F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.WHEAT_SEEDS);
	}
}
