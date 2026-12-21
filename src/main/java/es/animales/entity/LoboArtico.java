package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Lobo ártico: agresivo y en manada. Caza de noche, aúlla a la luna y si atacas a uno vienen todos. */
public class LoboArtico extends AnimalBase {
	public static final int ESP_AULLAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH,
		null, 0.55F, 0.0F);

	public LoboArtico(final EntityType<? extends LoboArtico> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 18.0).add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.45; }

	private static boolean esDeNoche(final Level level) {
		return level.getSkyDarken() >= 4;
	}

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return esDeNoche(level);
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_AULLAR, 60, 800, m -> esDeNoche(m.level()),
			m -> { if (m.tickCount % 60 == 10) m.playSound(SoundEvents.FOX_SCREECH, 3.0F, 0.45F); }));
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int OLFATEAR_NIEVE = 1, CAVAR = 2, TUMBARSE = 3, REVOLCARSE = 4, AULLAR = 5, ESTIRARSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 19) {
			this.empezarAccion(OLFATEAR_NIEVE, 100);
		} else if (dado >= 19 && dado < 32) {
			this.empezarAccion(CAVAR, 100);
		} else if (dado >= 32 && dado < 53) {
			this.empezarAccion(TUMBARSE, 260);
		} else if (dado >= 53 && dado < 65) {
			this.empezarAccion(REVOLCARSE, 110);
		} else if (dado >= 65 && dado < 80) {
			this.empezarAccion(AULLAR, 110);
		} else if (dado >= 80 && dado < 95) {
			this.empezarAccion(ESTIRARSE, 90);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR_NIEVE) {
			if (pasados % 18 == 6) {
				this.playSound(SoundEvents.SNOW_STEP, 0.4F, 1F);
			}
			if (pasados % 8 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == CAVAR) {
			if (pasados % 7 == 6) {
				this.playSound(SoundEvents.SNOW_BREAK, 0.6F, 1.1F);
			}
			if (pasados % 4 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 140 == 6) {
				this.playSound(SoundEvents.FOX_AMBIENT, 0.15F, 0.6F);
			}
		}
		if (accion == REVOLCARSE) {
			if (pasados % 12 == 6) {
				this.playSound(SoundEvents.SNOW_STEP, 0.5F, 0.9F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == AULLAR) {
			if (pasados % 50 == 6) {
				this.playSound(SoundEvents.FOX_SCREECH, 0.5F, 0.7F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 50 ? 0 : dado < 70 ? 1 : dado < 93 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 0.95 : this.variante() == 2 ? 1.05 : this.variante() == 3 ? 1.0 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MUTTON) || s.is(Items.BEEF) || s.is(Items.RABBIT);
	}
}
