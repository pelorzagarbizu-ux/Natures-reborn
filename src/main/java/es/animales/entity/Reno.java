package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * Reno: pacífico, vive en manadas en la nieve. Escarba la nieve con las pezuñas para comer el liquen de debajo.
 * Muy de vez en cuando (1 de cada 40) nace un reno de nariz roja, que además brilla un poco de noche.
 */
public class Reno extends AnimalBase {
	public static final int ESP_ESCARBAR = 0;
	public static final int VARIANTE_NARIZ_ROJA = 1;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.GOAT_AMBIENT, SoundEvents.GOAT_HURT, SoundEvents.GOAT_DEATH,
		SoundEvents.GOAT_STEP, 0.55F, 0.1F);
	private static final DustParticleOptions ROJO = new DustParticleOptions(0xFF2020, 0.8F);

	public Reno(final EntityType<? extends Reno> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.26)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	public boolean narizRoja() { return this.variante() == VARIANTE_NARIZ_ROJA; }

	@Override
	protected Component getTypeName() {
		return this.narizRoja() ? Component.translatable("entity.animales.reno_nariz_roja") : super.getTypeName();
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ESCARBAR, 60, 500, m -> true, m -> {
			if (m.tickCount % 10 == 0 && m.level() instanceof ServerLevel sl) {
				Vec3 frente = m.position().add(m.getLookAngle().scale(0.8));
				boolean nieve = sl.getBlockState(m.blockPosition()).is(Blocks.SNOW) || sl.getBlockState(m.blockPosition().below()).is(Blocks.SNOW_BLOCK);
				sl.sendParticles(nieve ? ParticleTypes.SNOWFLAKE : ParticleTypes.CLOUD, frente.x, m.getY() + 0.1, frente.z, 4, 0.2, 0.05, 0.2, 0.02);
				m.playSound(SoundEvents.SNOW_BREAK, 0.6F, 1.0F);
			}
		}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 3 ? 0.84 : this.variante() == 2 ? 1.06 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.narizRoja() && !Util.esDeDia(level) && this.tickCount % 6 == 0) {
			Vec3 nariz = this.position().add(this.getLookAngle().scale(1.1)).add(0, this.getBbHeight() * 0.72, 0);
			level.sendParticles(ROJO, nariz.x, nariz.y, nariz.z, 1, 0.03, 0.03, 0.03, 0.0);
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int TUMBARSE = 1, SACUDIRSE = 2, RETOZAR = 3, RASCARSE = 4, ESTIRARSE = 5, ALZAR_CABEZA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 19) {
			this.empezarAccion(TUMBARSE, 240);
		} else if (dado >= 19 && dado < 33) {
			this.empezarAccion(SACUDIRSE, 40);
		} else if (dado >= 33 && dado < 47) {
			this.empezarAccion(RETOZAR, 60);
		} else if (dado >= 47 && dado < 61) {
			this.empezarAccion(RASCARSE, 80);
		} else if (dado >= 61 && dado < 77) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 77 && dado < 93) {
			this.empezarAccion(ALZAR_CABEZA, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == TUMBARSE) {
			if (pasados % 50 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 0.7F);
			}
		}
		if (accion == SACUDIRSE) {
			if (pasados % 6 == 5) {
				this.playSound(SoundEvents.SNOW_STEP, 0.7F, 1.2F);
			}
			if (pasados % 4 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == RETOZAR) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.GOAT_LONG_JUMP, 0.6F, 1.2F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == RASCARSE) {
			if (pasados % 60 == 6) {
				this.playSound(SoundEvents.GOAT_AMBIENT, 0.4F, 0.8F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { if (this.random.nextInt(40) == 0) { return VARIANTE_NARIZ_ROJA; } int dado = this.random.nextInt(10); return dado < 6 ? 0 : dado < 8 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.MOSS_BLOCK);
	}
}
