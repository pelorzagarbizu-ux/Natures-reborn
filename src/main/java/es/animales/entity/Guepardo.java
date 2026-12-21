package es.animales.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import es.animales.AnimalesMod;

/**
 * Guepardo: el más rápido. Acecha agachado y luego esprinta a toda velocidad, pero solo aguanta unos segundos:
 * después se agota, jadea y tiene que descansar antes de volver a cazar. Caza de día.
 */
public class Guepardo extends AnimalBase {
	private static final AttributeModifier SPRINT = new AttributeModifier(AnimalesMod.id("sprint"), 0.9, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH,
		null, 0.85F, 0.0F);
	private int sprint;
	private int agotado;

	public Guepardo(final EntityType<? extends Guepardo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.FOLLOW_RANGE, 28.0);
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return this.agotado == 0; }
	@Override protected double distanciaAtaque() { return 10.0; }

	public boolean agotadoAhora() { return this.agotado > 0; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Rabbit.class, 30, true, false, null));
	}

	@Override
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) {
		return Util.esDeDia(level) && this.agotado == 0;
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 2 ? 0.94 : this.variante() == 1 ? 1.05 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		AttributeInstance vel = this.getAttribute(Attributes.MOVEMENT_SPEED);
		LivingEntity t = this.getTarget();
		if (this.agotado > 0) {
			this.agotado--;
			this.setTarget(null);
			if (this.tickCount % 15 == 0) {
				this.playSound(SoundEvents.FOX_SNIFF, 0.6F, 1.6F);
			}
		} else if (t != null && !this.estaAcechando() && this.sprint < 120) {
			this.sprint++;
			if (vel != null && !vel.hasModifier(SPRINT.id())) {
				vel.addTransientModifier(SPRINT);
			}
			if (this.tickCount % 2 == 0) {
				level.sendParticles(ParticleTypes.POOF, this.getX(), this.getY() + 0.1, this.getZ(), 1, 0.1, 0, 0.1, 0.0);
			}
		} else if (this.sprint >= 120) {
			this.sprint = 0;
			this.agotado = 200;   // 10 segundos sin poder cazar
		} else if (t == null) {
			this.sprint = Math.max(0, this.sprint - 2);
		}
		if (vel != null && (this.agotado > 0 || t == null) && vel.hasModifier(SPRINT.id())) {
			vel.removeModifier(SPRINT.id());
		}
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.agotado > 140;
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.agotado > 0 ? 1.0F : 0.0F;   // jadeando, tumbado
			case 2 -> this.getTarget() != null && !this.estaAcechando() ? 1.0F : 0.0F;   // esprint
			default -> 0.0F;
		};
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int SENTARSE = 1, CHIRRIAR = 2, TUMBARSE = 3, REVOLCARSE = 4, ESTIRARSE = 5, LAMERSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(SENTARSE, 160);
		} else if (dado >= 20 && dado < 36) {
			this.empezarAccion(CHIRRIAR, 70);
		} else if (dado >= 36 && dado < 56) {
			this.empezarAccion(TUMBARSE, 260);
		} else if (dado >= 56 && dado < 72 && !this.isBaby()) {
			this.empezarAccion(REVOLCARSE, 100);
		} else if (dado >= 72 && dado < 86) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 86 && dado < 91) {
			this.empezarAccion(LAMERSE, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CHIRRIAR) {
			if (pasados % 10 == 6) {
				this.playSound(SoundEvents.OCELOT_AMBIENT, 0.8F, 1.6F);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 120 == 6) {
				this.playSound(SoundEvents.OCELOT_AMBIENT, 0.25F, 0.7F);
			}
		}
		if (accion == REVOLCARSE) {
			if (pasados % 40 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 1.5F);
			}
			if (pasados % 6 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.COARSE_DIRT.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == LAMERSE) {
			if (pasados % 20 == 6) {
				this.playSound(SoundEvents.GOAT_EAT, 0.3F, 0.8F);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 60 ? 0 : dado < 80 ? 2 : dado < 93 ? 3 : 1; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT) || s.is(Items.CHICKEN);
	}
}
