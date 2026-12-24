package es.animales.entity;

import es.animales.ModItems;
import java.util.EnumSet;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

/**
 * Emú: cotilla profesional. Si te ve, te sigue a unos pasos para enterarse de lo que haces.
 */
public class Emu extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PARROT_AMBIENT, SoundEvents.PARROT_HURT, SoundEvents.PARROT_DEATH, null, 0.4F, 0.1F);
	public static final int PICOTEAR = 1, CURIOSEAR = 2, SACUDIRSE = 3, ALISARSE = 4, RETUMBAR = 5, REVOLCARSE = 6;
	private int curioso, esperaCotilleo = 200;

	public Emu(final EntityType<? extends Emu> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 22.0).add(Attributes.MOVEMENT_SPEED, 0.27).add(Attributes.ATTACK_DAMAGE, 5.0).add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.7; }

	public boolean corre() { return this.getDeltaMovement().horizontalDistanceSqr() > 0.02; }

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.corre() && !this.isInWater() ? 1.0F : 0.0F; }

	public boolean cotilleando() { return this.curioso > 0; }

	/** A partir de ahora no le quita ojo. */
	public void cotillear(final int ticks) { this.curioso = ticks; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new CotillaGoal());
	}

	/** Lo sigue a unos pasos; si se para, se acerca, ladea la cabeza y lo mira con un ojo y con el otro. */
	private final class CotillaGoal extends Goal {
		private @Nullable Player quien;

		CotillaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			if (Emu.this.curioso <= 0 || Emu.this.getTarget() != null || Emu.this.accion() != 0) {
				return false;
			}
			this.quien = Emu.this.level().getNearestPlayer(Emu.this, 20);
			return this.quien != null && !this.quien.isSpectator();
		}

		@Override public boolean canContinueToUse() { return Emu.this.curioso > 0 && this.quien != null && this.quien.isAlive() && Emu.this.getTarget() == null && Emu.this.accion() == 0 && Emu.this.distanceToSqr(this.quien) < 576; }

		@Override
		public void tick() {
			Emu yo = Emu.this;
			yo.getLookControl().setLookAt(this.quien, 30F, 30F);
			double d = yo.distanceToSqr(this.quien);
			if (d > 20) {
				if (yo.tickCount % 10 == 0 || yo.getNavigation().isDone()) {
					yo.getNavigation().moveTo(this.quien, d > 100 ? 1.6 : 1.0);
				}
			} else {
				yo.getNavigation().stop();
				if (yo.onGround() && yo.random.nextInt(50) == 0) {
					yo.empezarAccion(CURIOSEAR, 112);
				}
			}
		}

		@Override public void stop() { Emu.this.getNavigation().stop(); }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(PICOTEAR, 110);
		} else if (dado < 44) {
			this.empezarAccion(CURIOSEAR, 112);
		} else if (dado < 58) {
			this.empezarAccion(SACUDIRSE, 60);
		} else if (dado < 76) {
			this.empezarAccion(ALISARSE, 110);
		} else if (dado < 90) {
			this.empezarAccion(RETUMBAR, 74);
		} else {
			this.empezarAccion(REVOLCARSE, 140);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == RETUMBAR && (pasados == 12 || pasados == 36)) {
			this.llamar("grito", 0.9F);
		}
		if (accion == REVOLCARSE && pasados > 16 && pasados < 120 && pasados % 8 == 0) {
				BlockState suelo = level.getBlockState(this.blockPosition().below());
				if (!suelo.isAir()) {
					level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * 0.2, this.getY() + 0.1, this.getZ() + this.getLookAngle().z * 0.2, 8, 0.2, 0.05, 0.2, 0.05);
				}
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
		if (this.curioso > 0) {
			this.curioso--;
		} else if (--this.esperaCotilleo <= 0) {
			this.esperaCotilleo = 60;
			Player p = level.getNearestPlayer(this, 14);
			if (p != null && !p.isSpectator() && !this.isBaby() && this.random.nextInt(3) == 0) {
				this.cotillear(300 + this.random.nextInt(500));
				this.esperaCotilleo = 800 + this.random.nextInt(1600);
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.WHEAT_SEEDS) || s.is(ModItems.GRILLO);
	}
}
