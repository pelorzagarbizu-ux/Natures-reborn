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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Picozapato: se queda como una estatua junto al agua y, de pronto, se deja caer entero sobre el pez.
 * Si lo saludas agachándote, te devuelve la reverencia.
 */
public class Picozapato extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.4F, 0.08F);
	public static final int ALISARSE = 1, ESTATUA = 2, REVERENCIA = 3, ESTIRAR_ALAS = 4, UNA_PATA = 5, SACUDIR_PLUMAS = 6;
	public static final int ESP_REVERENCIA = 0;
	private boolean pescando;
	private int esperaPesca = 200, esperaSaludo;

	public Picozapato(final EntityType<? extends Picozapato> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.19).add(Attributes.ATTACK_DAMAGE, 5.0);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new EstatuaGoal());
	}

	public boolean pescando() { return this.pescando; }

	/** Para las pruebas: que se ponga a pescar ya. */
	public void saltarEspera() { this.esperaPesca = 0; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.pescando ? 1.0F : 0.0F; }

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

	/** Minutos sin mover una pluma, hasta que algo pasa por delante. */
	private final class EstatuaGoal extends Goal {
		private int ticks;

		EstatuaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			Picozapato yo = Picozapato.this;
			return yo.esperaPesca <= 0 && !yo.isBaby() && yo.onGround() && yo.random.nextInt(reducedTickDelay(20)) == 0 && yo.hayAgua();
		}

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void start() {
			this.ticks = 0;
			Picozapato.this.getNavigation().stop();
			Picozapato.this.terminarAccion();
			Picozapato.this.pescando = true;
		}

		@Override
		public boolean canContinueToUse() { return Picozapato.this.pescando && this.ticks < 1200 && Picozapato.this.hurtTime == 0; }

		@Override
		public void tick() {
			Picozapato yo = Picozapato.this;
			this.ticks++;
			yo.getNavigation().stop();
			if (this.ticks < 20 || this.ticks % 4 != 0) {
				return;
			}
			for (Mob m : Util.cerca(yo, Mob.class, 2.2)) {
				if (pica(m)) {
					ServerLevel l = (ServerLevel) yo.level();
					yo.lookAt(m, 360F, 60F);
					yo.yBodyRot = yo.getYRot();
					l.broadcastEntityEvent(yo, EVENTO_ATAQUE);
					yo.playSound(SoundEvents.PLAYER_SPLASH, 0.6F, 0.9F);
					m.hurtServer(l, yo.damageSources().mobAttack(yo), 12.0F);
					l.sendParticles(ParticleTypes.SPLASH, m.getX(), m.getY() + 0.3, m.getZ(), 20, 0.3, 0.2, 0.3, 0.1);
					yo.heal(4.0F);
					yo.pescando = false;
					return;
				}
			}
		}

		@Override
		public void stop() {
			Picozapato.this.pescando = false;
			Picozapato.this.esperaPesca = 400 + Picozapato.this.random.nextInt(800);
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 18) {
			this.empezarAccion(ALISARSE, 120);
		} else if (dado < 48) {
			this.empezarAccion(ESTATUA, 340);
		} else if (dado < 60) {
			this.empezarAccion(REVERENCIA, 80);
		} else if (dado < 74) {
			this.empezarAccion(ESTIRAR_ALAS, 110);
		} else if (dado < 88) {
			this.empezarAccion(UNA_PATA, 180);
		} else {
			this.empezarAccion(SACUDIR_PLUMAS, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == REVERENCIA && pasados == 16) {
			this.llamar("voz", 0.7F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 1.0; case 3 -> 0.95; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.esperaPesca > 0) {
			this.esperaPesca--;
		}
		// educación ante todo: devuelve la reverencia a quien se agacha delante
		if (this.tickCount % 10 == 0 && this.tickCount > this.esperaSaludo && !this.isBaby()) {
			Player p = level.getNearestPlayer(this, 5);
			if (p != null && !p.isSpectator() && p.isShiftKeyDown()) {
				this.esperaSaludo = this.tickCount + 160;
				this.pescando = false;
				this.getNavigation().stop();
				this.lookAt(p, 360F, 30F);
				this.animacionEspecial(ESP_REVERENCIA);
				this.llamar("voz", 0.8F);
				level.sendParticles(ParticleTypes.HEART, this.getX(), this.getY() + 2.0, this.getZ(), 2, 0.3, 0.2, 0.3, 0);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
