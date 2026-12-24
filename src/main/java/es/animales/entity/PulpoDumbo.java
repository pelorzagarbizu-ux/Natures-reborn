package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

/**
 * Pulpo dumbo: vive tan hondo que casi nadie lo ha visto. Nada moviendo las orejas y viene a ver quién eres.
 */
public class PulpoDumbo extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.SQUID_HURT, SoundEvents.SQUID_DEATH, null, 1.4F, 0.0F);
	public static final int PARAGUAS = 1, TAPARSE = 2, VOLTERETA = 3, SALUDAR = 4, PEONZA = 5;
	public static final int ESP_SUSTO = 0;
	private int curioso, espera = 200;

	public PulpoDumbo(final EntityType<? extends PulpoDumbo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	public boolean curioso() { return this.curioso > 0; }

	/** Viene a verte de cerca un rato. */
	public void curiosear(final int ticks) { this.curioso = ticks; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(4, new CuriosoGoal());
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		boolean golpe = super.hurtServer(level, source, damage);
		if (golpe && this.isAlive()) {
			this.curioso = 0;
			this.espera = 1200;
			this.animacionEspecial(ESP_SUSTO);
			level.sendParticles(ParticleTypes.GLOW_SQUID_INK, this.getX(), this.getY() + 0.4, this.getZ(), 16, 0.3, 0.3, 0.3, 0.04);
		}
		return golpe;
	}

	private final class CuriosoGoal extends Goal {
		private @Nullable Player quien;

		CuriosoGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			PulpoDumbo yo = PulpoDumbo.this;
			this.quien = yo.curioso() && yo.accion() == 0 ? yo.level().getNearestPlayer(yo, 16) : null;
			return this.quien != null && !this.quien.isSpectator();
		}

		@Override public boolean canContinueToUse() { return PulpoDumbo.this.curioso() && PulpoDumbo.this.accion() == 0 && this.quien != null && this.quien.isAlive() && PulpoDumbo.this.distanceToSqr(this.quien) < 400; }

		@Override
		public void tick() {
			PulpoDumbo yo = PulpoDumbo.this;
			yo.getLookControl().setLookAt(this.quien, 30F, 30F);
			if (yo.distanceToSqr(this.quien) > 6) {
				if (yo.tickCount % 10 == 0 || yo.getNavigation().isDone()) {
					yo.getNavigation().moveTo(this.quien, 1.1);
				}
			} else {
				yo.getNavigation().stop();
				if (yo.random.nextInt(30) == 0) {
					if (yo.random.nextBoolean()) {
						yo.empezarAccion(SALUDAR, 96);
					} else {
						yo.empezarAccion(TAPARSE, 100);
					}
				}
			}
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 26) {
			this.empezarAccion(PARAGUAS, 110);
		} else if (dado < 44) {
			this.empezarAccion(TAPARSE, 100);
		} else if (dado < 62) {
			this.empezarAccion(VOLTERETA, 72);
		} else if (dado < 80) {
			this.empezarAccion(SALUDAR, 96);
		} else {
			this.empezarAccion(PEONZA, 90);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 46 ? 0 : dado < 72 ? 1 : dado < 94 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.9; case 2 -> 0.95; case 3 -> 1.0; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.curioso > 0) {
			this.curioso--;
		} else if (--this.espera <= 0) {
			this.espera = 100;
			Player p = level.getNearestPlayer(this, 14);
			if (p != null && p.isInWater() && !p.isSpectator() && this.random.nextInt(2) == 0) {
				this.curiosear(300 + this.random.nextInt(300));
				this.espera = 1200;
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
