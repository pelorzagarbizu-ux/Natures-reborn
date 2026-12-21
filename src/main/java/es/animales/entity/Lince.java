package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Lince ibérico: tímido y solitario. Caza conejos acechando agachado entre la hierba y remata con un salto.
 * Con las personas es neutral: solo se defiende. De vez en cuando se lame la zarpa.
 */
public class Lince extends AnimalBase {
	public static final int ESP_ACICALARSE = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.OCELOT_AMBIENT, SoundEvents.OCELOT_HURT, SoundEvents.OCELOT_DEATH,
		null, 0.8F, 0.1F);
	private int salto;

	public Lince(final EntityType<? extends Lince> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 16.0).add(Attributes.MOVEMENT_SPEED, 0.3)
			.add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FOLLOW_RANGE, 24.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acecha() { return true; }
	@Override protected double distanciaAtaque() { return 5.0; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Rabbit.class, 40, true, false, null));
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ACICALARSE, 50, 700, m -> true, m -> {}));
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = this.variante() == 1 ? 1.1 : this.variante() == 2 ? 0.92 : this.variante() == 3 ? 1.05 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.salto > 0) {
			this.salto--;
		}
		LivingEntity t = this.getTarget();
		// salto final de la emboscada
		if (t != null && this.salto == 0 && this.onGround() && this.distanceToSqr(t) < 16 && this.distanceToSqr(t) > 3) {
			Vec3 d = t.position().subtract(this.position()).normalize();
			this.setDeltaMovement(d.x * 0.7, 0.42, d.z * 0.7);
			this.salto = 60;
			this.playSound(SoundEvents.OCELOT_HURT, 0.7F, 1.4F);
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.salto > 45 ? 1.0F : 0.0F;   // en el aire, saltando
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int ABALANZARSE = 1, ESCUCHAR = 2, TUMBARSE = 3, OLFATEAR_NIEVE = 4, ESTIRARSE = 5, LAMERSE = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 16 && !this.isBaby()) {
			this.empezarAccion(ABALANZARSE, 50);
		} else if (dado >= 16 && dado < 37) {
			this.empezarAccion(ESCUCHAR, 100);
		} else if (dado >= 37 && dado < 58) {
			this.empezarAccion(TUMBARSE, 260);
		} else if (dado >= 58 && dado < 74) {
			this.empezarAccion(OLFATEAR_NIEVE, 100);
		} else if (dado >= 74 && dado < 89) {
			this.empezarAccion(ESTIRARSE, 90);
		} else if (dado >= 89 && dado < 94) {
			this.empezarAccion(LAMERSE, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == ABALANZARSE) {
			if (pasados % 16 == 6) {
				this.playSound(SoundEvents.GOAT_LONG_JUMP, 0.4F, 1.5F);
			}
			if (pasados % 12 == 0) {
				level.sendParticles(new net.minecraft.core.particles.BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK,
					net.minecraft.world.level.block.Blocks.SNOW_BLOCK.defaultBlockState()), this.getX(), this.getY() + 0.1, this.getZ(), 8, 0.6, 0.2, 0.6, 0.1);
			}
		}
		if (accion == TUMBARSE) {
			if (pasados % 120 == 6) {
				this.playSound(SoundEvents.OCELOT_AMBIENT, 0.2F, 0.8F);
			}
		}
		if (accion == OLFATEAR_NIEVE) {
			if (pasados % 18 == 6) {
				this.playSound(SoundEvents.SNOW_STEP, 0.4F, 1.2F);
			}
			if (pasados % 8 == 0) {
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
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 40 ? 0 : dado < 65 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.RABBIT);
	}
}
