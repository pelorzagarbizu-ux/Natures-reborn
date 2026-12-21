package es.animales.entity;

import es.animales.ModItems;
import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Jabalí: neutral. Va a lo suyo hozando el suelo; si le atacas, embiste junto a su piara. */
public class Jabali extends AnimalBase {
	public static final int ESP_HOZAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.HOGLIN_AMBIENT, SoundEvents.HOGLIN_HURT,
		SoundEvents.HOGLIN_DEATH, SoundEvents.HOGLIN_STEP, 1.3F, 0.12F);

	public Jabali(final EntityType<? extends Jabali> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes()
			.add(Attributes.MAX_HEALTH, 16.0)
			.add(Attributes.MOVEMENT_SPEED, 0.25)
			.add(Attributes.ATTACK_DAMAGE, 4.0)
			.add(Attributes.ATTACK_KNOCKBACK, 1.2)
			.add(Attributes.FOLLOW_RANGE, 16.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_HOZAR, 50, 300,
			m -> m.level().getBlockState(m.blockPosition().below()).is(BlockTags.DIRT), Jabali::hozar));
	}

	private static void hozar(final AnimalBase m) {
		if (m.level() instanceof ServerLevel sl && m.tickCount % 6 == 0) {
			BlockPos debajo = m.blockPosition().below();
			BlockState st = sl.getBlockState(debajo);
			double ax = -Math.sin(m.getYRot() * Math.PI / 180) * 0.9;
			double az = Math.cos(m.getYRot() * Math.PI / 180) * 0.9;
			sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, st), m.getX() + ax, m.getY() + 0.1, m.getZ() + az, 4, 0.15, 0.05, 0.15, 0.05);
			if (m.getRandom().nextInt(3) == 0) {
				m.playSound(SoundEvents.HOGLIN_STEP, 0.4F, 1.6F);
			}
		}
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int REVOLCARSE = 1, TUMBARSE = 2, ROZARSE = 3, OLFATEAR = 4, ESTIRARSE = 5, ESTIRAR_PATA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 19) {
			this.empezarAccion(REVOLCARSE, 110);
		} else if (dado >= 19 && dado < 38) {
			this.empezarAccion(TUMBARSE, 260);
		} else if (dado >= 38 && dado < 55) {
			this.empezarAccion(ROZARSE, 100);
		} else if (dado >= 55 && dado < 72) {
			this.empezarAccion(OLFATEAR, 90);
		} else if (dado >= 72 && dado < 86) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 86 && dado < 90) {
			this.empezarAccion(ESTIRAR_PATA, 80);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == REVOLCARSE) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.HOGLIN_AMBIENT, 0.5F, 1.4F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.MUD.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 90 == 6) {
				this.playSound(SoundEvents.HOGLIN_AMBIENT, 0.25F, 0.6F);
			}
		}
		if (accion == ROZARSE) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.HOGLIN_STEP, 0.6F, 1.3F);
			}
			if (pasados % 7 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.OAK_LOG.defaultBlockState()), this.getX(), this.getY() + 1.6, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == OLFATEAR) {
			if (pasados % 18 == 6) {
				this.playSound(SoundEvents.HOGLIN_STEP, 0.3F, 1.9F);
			}
		}
	}

	@Override public int variantes() { return 3; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(10); return dado < 6 ? 0 : dado < 8 ? 1 : 2; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 0.92 : this.variante() == 2 ? 1.15 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.CARROT) || s.is(Items.POTATO) || s.is(Items.BEETROOT) || s.is(ModItems.BELLOTA);
	}
}
