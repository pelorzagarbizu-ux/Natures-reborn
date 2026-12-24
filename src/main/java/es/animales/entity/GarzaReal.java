package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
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
import org.jspecify.annotations.Nullable;

/**
 * Garza real: se clava en la orilla como una estatua y, cuando pasa un pez, arponazo.
 */
public class GarzaReal extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.6F, 0.05F);
	public static final int ALISARSE = 1, ESTIRAR_ALAS = 2, SACUDIRSE = 3, UNA_PATA = 4, TOMAR_EL_SOL = 5, GRAZNAR = 6;
	public static final int ESP_TRAGAR = 0;
	private boolean pescando;
	private int esperaPesca = 200, tragar;

	public GarzaReal(final EntityType<? extends GarzaReal> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.2).add(Attributes.FLYING_SPEED, 0.55).add(Attributes.ATTACK_DAMAGE, 4.0).add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean vuela() { return true; }

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && !this.onGround() && !this.isInWater() || i == 2 && this.pescando ? 1.0F : 0.0F;
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(3, new EstatuaGoal());
	}

	public boolean pescando() { return this.pescando; }

	/** Para las pruebas: que se ponga a pescar ya. */
	public void saltarEspera() { this.esperaPesca = 0; }

	private static boolean pica(final LivingEntity e) {
		return e.isAlive() && (e instanceof AbstractFish || e instanceof RanaCueva || e instanceof SapoPartero || e instanceof net.minecraft.world.entity.animal.frog.Frog
			|| e instanceof AnimalBase a && a.acuatico() && a.getBbWidth() < 0.8F);
	}

	private boolean hayAgua() {
		for (BlockPos p : BlockPos.betweenClosed(this.blockPosition().offset(-2, -1, -2), this.blockPosition().offset(2, 0, 2))) {
			if (this.level().getFluidState(p).is(FluidTags.WATER)) {
				return true;
			}
		}
		return false;
	}

	/** Una orilla cercana: suelo firme con agua al lado. */
	private @Nullable BlockPos orilla() {
		for (int k = 0; k < 120; k++) {
			BlockPos p = this.blockPosition().offset(this.random.nextInt(33) - 16, this.random.nextInt(9) - 5, this.random.nextInt(33) - 16);
			if (this.level().getBlockState(p).isAir() && this.level().getBlockState(p.below()).isFaceSturdy(this.level(), p.below(), net.minecraft.core.Direction.UP)) {
				for (net.minecraft.core.Direction d : net.minecraft.core.Direction.Plane.HORIZONTAL) {
					if (this.level().getFluidState(p.relative(d).below()).is(FluidTags.WATER)) {
						return p;
					}
				}
			}
		}
		return null;
	}

	/** Vuela a la orilla, se queda de piedra y espera. */
	private final class EstatuaGoal extends Goal {
		private int ticks, viaje;

		EstatuaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			GarzaReal yo = GarzaReal.this;
			if (yo.esperaPesca > 0 || yo.isBaby() || yo.accion() != 0 || yo.random.nextInt(reducedTickDelay(20)) != 0) {
				return false;
			}
			this.viaje = 0;
			if (yo.onGround() && yo.hayAgua()) {
				return true;
			}
			BlockPos p = yo.orilla();
			if (p == null) {
				yo.esperaPesca = 200;
				return false;
			}
			this.viaje = 200;
			yo.getNavigation().moveTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, 1.1);
			return true;
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void start() {
			this.ticks = 0;
			GarzaReal.this.terminarAccion();
		}

		@Override
		public boolean canContinueToUse() { return this.ticks < 1000 && GarzaReal.this.hurtTime == 0 && GarzaReal.this.esperaPesca <= 0; }

		@Override
		public void tick() {
			GarzaReal yo = GarzaReal.this;
			if (this.viaje > 0) {
				this.viaje--;
				if (yo.onGround() && yo.hayAgua()) {
					this.viaje = 0;
				} else if (this.viaje == 0 || yo.getNavigation().isDone() && yo.onGround()) {
					yo.esperaPesca = 200;
				}
				return;
			}
			yo.getNavigation().stop();
			yo.pescando = yo.onGround() || yo.isInWater();
			if (++this.ticks < 20 || this.ticks % 4 != 0) {
				return;
			}
			for (Mob m : Util.cerca(yo, Mob.class, 2.4)) {
				if (pica(m)) {
					ServerLevel l = (ServerLevel) yo.level();
					yo.lookAt(m, 360F, 60F);
					yo.yBodyRot = yo.getYRot();
					l.broadcastEntityEvent(yo, EVENTO_ATAQUE);
					yo.playSound(SoundEvents.PLAYER_SPLASH, 0.6F, 1.1F);
					m.hurtServer(l, yo.damageSources().mobAttack(yo), 10.0F);
					l.sendParticles(ParticleTypes.SPLASH, m.getX(), m.getY() + 0.3, m.getZ(), 16, 0.2, 0.2, 0.2, 0.1);
					yo.heal(4.0F);
					yo.tragar = 16;
					yo.esperaPesca = 600 + yo.random.nextInt(1200);
					return;
				}
			}
		}

		@Override
		public void stop() {
			GarzaReal.this.pescando = false;
			GarzaReal.this.esperaPesca = Math.max(GarzaReal.this.esperaPesca, 400);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 22) {
			this.empezarAccion(ALISARSE, 120);
		} else if (dado < 38) {
			this.empezarAccion(ESTIRAR_ALAS, 100);
		} else if (dado < 52) {
			this.empezarAccion(SACUDIRSE, 60);
		} else if (dado < 70) {
			this.empezarAccion(UNA_PATA, 180);
		} else if (dado < 86) {
			this.empezarAccion(TOMAR_EL_SOL, 162);
		} else {
			this.empezarAccion(GRAZNAR, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == GRAZNAR && pasados == 6) {
			this.llamar("grito", 0.9F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 72 ? 1 : dado < 92 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.0; case 2 -> 1.08; case 3 -> 1.02; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaPesca > 0) {
			this.esperaPesca--;
		}
		if (this.tragar > 0 && --this.tragar == 0) {
			this.animacionEspecial(ESP_TRAGAR);
			this.playSound(SoundEvents.GENERIC_EAT.value(), 0.4F, 0.8F);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
