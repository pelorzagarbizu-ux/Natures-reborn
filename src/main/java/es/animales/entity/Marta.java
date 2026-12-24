package es.animales.entity;

import es.animales.entity.ai.TroncoGoal;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Marta: persigue ardillas por el tronco arriba y salta tras ellas de árbol en árbol, copiando cada salto.
 */
public class Marta extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.FOX_AMBIENT, SoundEvents.FOX_HURT, SoundEvents.FOX_DEATH, null, 1.3F, 0.04F);
	public static final int OLFATEAR = 1, BAILE = 2, RASTREAR = 3, AFILAR_UNAS = 4, ASEARSE = 5, SIESTA = 6;
	private int saciado = 600;
	private boolean tras;

	/** Un paso del rastro de la ardilla. */
	private record Paso(Vec3 donde, float giro, boolean agarrada, boolean saltando, boolean bajando) {}

	public Marta(final EntityType<? extends Marta> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.3).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	/** 1: por el aire. 2: subiendo. 3: bajando cabeza abajo. */
	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.saltando() || i == 2 && this.agarrado() && !this.bajando() || i == 3 && this.bajando() ? 1.0F : 0.0F; }

	@Override
	protected void leerPropio(final ValueInput in) { this.setNoGravity(false); }

	/** Para las pruebas: que trepe ya. */
	public void impaciente() { this.goalSelector.addGoal(0, new TroncoGoal(this, 3, 2, () -> 1)); }

	/** Para las pruebas: con hambre. */
	public void hambrienta() { this.saciado = 0; }

	public boolean persiguiendo() { return this.tras; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(3, new PerseguirGoal());
		this.goalSelector.addGoal(5, new TroncoGoal(this, 6, 4, () -> 220));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Mob.class, 40, true, false,
			(e, l) -> !this.isBaby() && !this.tras && this.saciado <= 0 && (e instanceof RataMonte || e instanceof Rabbit r && r.isBaby())));
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		if (!objetivo.isAlive()) {
			this.saciado = 3600 + this.random.nextInt(3600);
			this.heal(4.0F);
		}
	}

	/** Corre tras la ardilla y, si trepa, repite su camino paso a paso unos instantes después. */
	private final class PerseguirGoal extends Goal {
		private final List<Paso> rastro = new ArrayList<>();
		private @Nullable Ardilla ardilla;
		private int ticks, voy;
		private boolean arriba;

		PerseguirGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			Marta yo = Marta.this;
			if (yo.saciado > 0 || yo.isBaby() || yo.getTarget() != null || yo.isInWater() || yo.agarrado() || !yo.onGround() || yo.random.nextInt(reducedTickDelay(10)) != 0) {
				return false;
			}
			for (Ardilla a : Util.cerca(yo, Ardilla.class, 12)) {
				if (a.isAlive() && !a.isTame() && yo.hasLineOfSight(a)) {
					this.ardilla = a;
					return true;
				}
			}
			return false;
		}

		@Override
		public void start() {
			this.rastro.clear();
			this.ticks = 0;
			this.voy = 0;
			this.arriba = false;
			Marta.this.tras = true;
			Marta.this.terminarAccion();
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public boolean canContinueToUse() {
			return this.ardilla != null && this.ardilla.isAlive() && Marta.this.hurtTime == 0 && Marta.this.getTarget() == null && (this.arriba ? this.voy < this.rastro.size() : this.ticks < 500 && Marta.this.distanceToSqr(this.ardilla) < 600);
		}

		@Override
		public void tick() {
			Marta yo = Marta.this;
			this.ticks++;
			if (this.ardilla.agarrado() || this.ardilla.saltando()) {
				if (this.rastro.size() < 2000) {
					this.rastro.add(new Paso(this.ardilla.position(), this.ardilla.getYRot(), this.ardilla.agarrado(), this.ardilla.saltando(), this.ardilla.bajando()));
				}
			} else if (!this.arriba && !this.rastro.isEmpty()) {
				this.rastro.clear();   // ya ha bajado: a correr otra vez
			}
			if (this.arriba) {
				Paso p = this.rastro.get(this.voy++);
				yo.trepar(p.agarrada, p.saltando);
				yo.bajar(p.bajando);
				yo.setNoGravity(true);
				yo.setDeltaMovement(Vec3.ZERO);
				yo.setPos(p.donde);
				yo.resetFallDistance();
				yo.setYRot(p.giro);
				yo.yBodyRot = p.giro;
				yo.yHeadRot = p.giro;
				if (p.saltando && (this.voy < 2 || !this.rastro.get(this.voy - 2).saltando)) {
					yo.playSound(SoundEvents.AZALEA_LEAVES_STEP, 0.5F, 0.9F);
				}
				return;
			}
			Vec3 meta = this.rastro.isEmpty() ? this.ardilla.position() : this.rastro.get(0).donde;
			if (this.ticks % 5 == 1 || yo.getNavigation().isDone()) {
				yo.getNavigation().moveTo(meta.x, meta.y, meta.z, 1.5);
			}
			yo.getLookControl().setLookAt(this.ardilla);
			double d = yo.position().distanceToSqr(meta);
			if (!this.rastro.isEmpty()) {
				if (d < 1.4 && this.rastro.size() > 12) {
					yo.getNavigation().stop();
					this.arriba = true;
				} else if (d < 4 && yo.getNavigation().isDone()) {
					yo.getMoveControl().setWantedPosition(meta.x, meta.y, meta.z, 1.3);
				}
			} else if (d < 1.2 && yo.level() instanceof ServerLevel sl) {
				yo.doHurtTarget(sl, this.ardilla);
				sl.broadcastEntityEvent(yo, EVENTO_ATAQUE);
			}
		}

		@Override
		public void stop() {
			Marta yo = Marta.this;
			yo.tras = false;
			yo.trepar(false, false);
			yo.setNoGravity(false);
			if (yo.saciado <= 0) {
				yo.saciado = 1200 + yo.random.nextInt(1800);   // se le escapó: otro día será
			}
			this.ardilla = null;
			this.rastro.clear();
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(OLFATEAR, 100);
		} else if (dado < 40) {
			this.empezarAccion(BAILE, 90);
		} else if (dado < 60) {
			this.empezarAccion(RASTREAR, 90);
		} else if (dado < 74) {
			this.empezarAccion(AFILAR_UNAS, 92);
		} else if (dado < 90) {
			this.empezarAccion(ASEARSE, 68);
		} else {
			this.empezarAccion(SIESTA, 206);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.05; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.CHICKEN) || s.is(Items.RABBIT) || s.is(Items.SWEET_BERRIES);
	}
}
