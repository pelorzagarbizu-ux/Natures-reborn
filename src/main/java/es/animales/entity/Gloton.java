package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * Glotón: pesa poco y no le tiene miedo a nadie. Se enfrenta a animales mucho más grandes, y a menudo son ellos los que se van.
 */
public class Gloton extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AGGRO, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 0.55F, 0.12F);
	public static final int OLFATEAR = 1, CAVAR = 2, GRUNIR = 3, RASCARSE = 4, ALERTA = 5, TUMBARSE = 6;
	public static final int ESP_ROER = 0, ESP_PLANTAR_CARA = 1;
	private int saciado = 2400;

	public Gloton(final EntityType<? extends Gloton> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 24.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ATTACK_DAMAGE, 6.0).add(Attributes.ARMOR, 5.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.6).add(Attributes.FOLLOW_RANGE, 18.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.45; }

	private static boolean leSacaTalla(final LivingEntity e, final Gloton g) { return e.getBbWidth() > g.getBbWidth() * 1.25F; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_ROER, 100, 700, m -> true, m -> {
			if (m.tickCount % 18 == 0) {
				m.playSound(SoundEvents.TURTLE_EGG_CRACK, 0.3F, 0.7F);
			}
		}));
		// cuando tiene hambre va a por animales salvajes, sean del tamaño que sean
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Animal.class, 60, true, false,
			(e, l) -> this.saciado <= 0 && !this.isBaby() && (e instanceof Rabbit || e instanceof AnimalBase a && !(a instanceof Gloton) && !a.isTame()
				&& !a.tieneCollar() && !a.acuatico() && !a.vuela() && a.getBbWidth() < 2.0F)));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		if (leSacaTalla(objetivo, this) && this.distanceTo(objetivo) < 10) {
			this.animacionEspecial(ESP_PLANTAR_CARA);
			this.llamar("grito", 1.0F);
			if (objetivo instanceof AnimalBase a && a.caracter() == Caracter.AGRESIVO && this.random.nextInt(2) == 0) {
				Vec3 lejos = DefaultRandomPos.getPosAway(a, 14, 5, this.position());
				a.setTarget(null);
				if (lejos != null) {
					a.getNavigation().moveTo(lejos.x, lejos.y, lejos.z, 1.4);   // hasta el lobo se lo piensa
				}
			}
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 9000 + this.random.nextInt(6000);
			this.heal(8.0F);
		}
	}

	/** Pelea contra alguien más grande: aguanta el doble. */
	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean grande = source.getDirectEntity() instanceof LivingEntity e && !(e instanceof Player) && leSacaTalla(e, this);
		return super.hurtServer(level, source, grande ? damage * 0.5F : damage);
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado < 46) {
			this.empezarAccion(CAVAR, 110);
		} else if (dado < 60) {
			this.empezarAccion(GRUNIR, 80);
		} else if (dado < 74) {
			this.empezarAccion(RASCARSE, 90);
		} else if (dado < 90) {
			this.empezarAccion(ALERTA, 100);
		} else {
			this.empezarAccion(TUMBARSE, 204);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == OLFATEAR && pasados % 22 == 6) {
			this.playSound(SoundEvents.SNIFFER_SNIFFING, 0.25F, 1.3F);
		}
		if (accion == CAVAR && pasados % 9 == 6) {
			this.playSound(SoundEvents.ARMADILLO_STEP, 0.3F, 0.8F);
			BlockState suelo = level.getBlockState(this.blockPosition().below());
			if (!suelo.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.5, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.5, 8, 0.2, 0.05, 0.2, 0.05);
			}
		}
		if (accion == GRUNIR && pasados % 32 == 6) {
			this.llamar("bajo", 0.5F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.08; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		// contra alguien más grande muerde con más saña
		AttributeInstance mordisco = this.getAttribute(Attributes.ATTACK_DAMAGE);
		double fuerza = this.getTarget() != null && leSacaTalla(this.getTarget(), this) ? 9.0 : 6.0;
		if (mordisco != null && mordisco.getBaseValue() != fuerza) {
			mordisco.setBaseValue(fuerza);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.MEAT);
	}
}
