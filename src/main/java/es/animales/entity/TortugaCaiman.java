package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Tortuga caimán: se tumba en el fondo con la boca abierta, mueve el gusanito de la lengua y espera. El pez que pica no vuelve.
 */
public class TortugaCaiman extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.TURTLE_HURT, SoundEvents.TURTLE_DEATH, SoundEvents.TURTLE_SHAMBLE, 0.6F, 0.15F);
	public static final int ESTIRAR_CUELLO = 1, PASTAR = 2, TOMAR_EL_SOL = 3, BOSTEZAR = 4, SACUDIR_CABEZA = 5;
	private boolean pescando;
	private int esperaPesca = 200;

	public TortugaCaiman(final EntityType<? extends TortugaCaiman> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.14).add(Attributes.ATTACK_DAMAGE, 8.0).add(Attributes.ARMOR, 12.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.9);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new PescaGoal());
	}

	/** Para las pruebas: que se ponga a pescar ya. */
	public void saltarEspera() { this.esperaPesca = 0; }

	public boolean pescando() { return this.pescando; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.pescando ? 1.0F : 0.0F; }

	private static boolean pica(final LivingEntity e) {
		return e.isAlive() && e.getBbWidth() < 0.8F && (e instanceof AbstractFish || e instanceof AnimalBase a && a.acuatico());
	}

	/** Delante del morro, donde baila el cebo. */
	private Vec3 boca() {
		return this.position().add(Vec3.directionFromRotation(0, this.yBodyRot).scale(this.getBbWidth() * 0.5 + 0.35)).add(0, 0.25, 0);
	}

	private final class PescaGoal extends Goal {
		private int ticks;

		PescaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			TortugaCaiman yo = TortugaCaiman.this;
			return yo.esperaPesca <= 0 && !yo.isBaby() && yo.isInWater() && yo.getTarget() == null && yo.random.nextInt(reducedTickDelay(20)) == 0;
		}

		@Override
		public void start() {
			this.ticks = 0;
			TortugaCaiman.this.getNavigation().stop();
			TortugaCaiman.this.pescando = true;
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public boolean canContinueToUse() {
			TortugaCaiman yo = TortugaCaiman.this;
			return this.ticks < 900 && yo.pescando && yo.isInWater() && yo.getTarget() == null && yo.hurtTime == 0;
		}

		@Override
		public void tick() {
			TortugaCaiman yo = TortugaCaiman.this;
			this.ticks++;
			yo.getNavigation().stop();
			yo.setDeltaMovement(0, yo.onGround() ? 0 : -0.06, 0);   // se deja caer al fondo
			if (this.ticks % 5 != 0 || this.ticks < 20) {
				return;
			}
			Vec3 b = yo.boca();
			for (Mob m : Util.cerca(yo, Mob.class, 6)) {
				if (!pica(m)) {
					continue;
				}
				double d = m.position().distanceToSqr(b);
				if (d < 0.8) {
					this.cerrar(m);
					return;
				}
				if (this.ticks % 20 == 0 && yo.random.nextInt(3) != 0) {
					m.getNavigation().moveTo(b.x, b.y, b.z, 1.1);   // ¿eso es un gusano?
				} else if (d < 4) {
					m.setDeltaMovement(m.getDeltaMovement().scale(0.8).add(b.subtract(m.position()).normalize().scale(0.05)));
				}
			}
		}

		private void cerrar(final Mob m) {
			TortugaCaiman yo = TortugaCaiman.this;
			ServerLevel l = (ServerLevel) yo.level();
			l.broadcastEntityEvent(yo, EVENTO_ATAQUE);
			yo.playSound(SoundEvents.EVOKER_FANGS_ATTACK, 0.7F, 1.2F);
			m.hurtServer(l, yo.damageSources().mobAttack(yo), 20.0F);
			l.sendParticles(ParticleTypes.BUBBLE, m.getX(), m.getY(), m.getZ(), 12, 0.2, 0.2, 0.2, 0.05);
			yo.heal(6.0F);
			yo.pescando = false;
		}

		@Override
		public void stop() {
			TortugaCaiman.this.pescando = false;
			TortugaCaiman.this.esperaPesca = 600 + TortugaCaiman.this.random.nextInt(1200);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 20) {
			this.empezarAccion(ESTIRAR_CUELLO, 120);
		} else if (dado < 34) {
			this.empezarAccion(PASTAR, 140);
		} else if (dado < 54) {
			this.empezarAccion(TOMAR_EL_SOL, 206);
		} else if (dado < 72) {
			this.empezarAccion(BOSTEZAR, 80);
		} else {
			this.empezarAccion(SACUDIR_CABEZA, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BOSTEZAR && pasados == 34) {
			this.llamar("bajo", 0.5F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 74 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.12; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaPesca > 0) {
			this.esperaPesca--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
