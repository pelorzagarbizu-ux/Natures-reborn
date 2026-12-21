package es.animales.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Tigre: agresivo y solitario. Acecha agachado, ruge al verte y se lanza de un salto. */
public class Tigre extends AnimalBase {
	public static final int ESP_RUGIDO = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.POLAR_BEAR_HURT,
		SoundEvents.POLAR_BEAR_DEATH, null, 0.55F, 0.0F);

	public Tigre(final EntityType<? extends Tigre> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes()
			.add(Attributes.MAX_HEALTH, 30.0)
			.add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 7.0)
			.add(Attributes.FOLLOW_RANGE, 24.0)
			.add(Attributes.KNOCKBACK_RESISTANCE, 0.3);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double velocidadAtaque() { return 1.45; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new LeapAtTargetGoal(this, 0.45F));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_RUGIDO);
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 1.6F, 0.6F);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 0.6F, 0.9F);
	}

	@Override
	public int getAmbientSoundInterval() { return 240; }

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int BEBER = 1, AFILARSE = 2, LAMERSE = 3, TUMBARSE = 4, ESTIRARSE = 5, OTEAR = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 15) {
			this.empezarAccion(BEBER, 110);
		} else if (dado >= 15 && dado < 32 && !this.isBaby()) {
			this.empezarAccion(AFILARSE, 100);
		} else if (dado >= 32 && dado < 50) {
			this.empezarAccion(LAMERSE, 100);
		} else if (dado >= 50 && dado < 70) {
			this.empezarAccion(TUMBARSE, 260);
		} else if (dado >= 70 && dado < 84) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 84 && dado < 91) {
			this.empezarAccion(OTEAR, 110);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BEBER) {
			if (pasados % 24 == 6) {
				this.playSound(SoundEvents.GENERIC_DRINK.value(), 0.5F, 1F);
			}
		}
		if (accion == AFILARSE) {
			if (pasados % 14 == 6) {
				this.playSound(SoundEvents.AXE_STRIP.value(), 0.5F, 1.3F);
			}
			if (pasados % 7 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.OAK_LOG.defaultBlockState()), this.getX(), this.getY() + 1.6, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == LAMERSE) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 0.8F);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 120 == 6) {
				this.playSound(SoundEvents.POLAR_BEAR_AMBIENT, 0.2F, 1F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 52 ? 0 : dado < 92 ? 1 : dado < 97 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.12 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.BEEF) || s.is(Items.PORKCHOP) || s.is(Items.MUTTON);
	}
}
