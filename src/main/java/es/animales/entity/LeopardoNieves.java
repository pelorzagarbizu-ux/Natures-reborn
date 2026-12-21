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

/** Leopardo de las nieves: agresivo y sigiloso. Acecha pegado a la nieve, salta desde lejos y no recibe daño por caída. */
public class LeopardoNieves extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH,
		null, 0.8F, 0.0F);

	public LeopardoNieves(final EntityType<? extends LeopardoNieves> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.32)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 24.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0)
			.add(Attributes.JUMP_STRENGTH, 0.6).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double distanciaAtaque() { return 6.0; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new LeapAtTargetGoal(this, 0.55F));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.playSound(SoundEvents.OCELOT_HURT, 0.6F, 0.5F);
	}

	@Override
	public int getAmbientSoundInterval() { return 300; }

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int SALTAR = 1, DORMIR = 2, VIGILAR = 3, REVOLCARSE = 4, ESTIRARSE = 5, LAMERSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16 && !this.isBaby()) {
			this.empezarAccion(SALTAR, 50);
		} else if (dado >= 16 && dado < 33) {
			this.empezarAccion(DORMIR, 300);
		} else if (dado >= 33 && dado < 50) {
			this.empezarAccion(VIGILAR, 110);
		} else if (dado >= 50 && dado < 66 && !this.isBaby()) {
			this.empezarAccion(REVOLCARSE, 100);
		} else if (dado >= 66 && dado < 79) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 79 && dado < 84) {
			this.empezarAccion(LAMERSE, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == SALTAR) {
			if (pasados % 16 == 6) {
				this.playSound(SoundEvents.GOAT_LONG_JUMP, 0.4F, 1.3F);
			}
			if (pasados % 12 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == DORMIR) {
			if (pasados % 90 == 6) {
				this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.2F, 1.3F);
			}
		}
		if (accion == REVOLCARSE) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.SNOW_STEP, 0.5F, 1F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == LAMERSE) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 0.8F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 70 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 2 ? 1.05 : this.variante() == 3 ? 0.95 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.MUTTON) || s.is(Items.RABBIT);
	}
}
