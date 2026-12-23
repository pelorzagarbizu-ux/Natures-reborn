package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import java.util.EnumSet;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Elefante marino: ronca, se echa arena por encima y los machos arreglan sus asuntos a golpes de pecho.
 */
public class ElefanteMarino extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.SNIFFER_IDLE, SoundEvents.HOGLIN_HURT, SoundEvents.HOGLIN_DEATH, null, 0.45F, 0.0F);
	public static final int BRAMAR = 1, RASCARSE = 2, SACUDIR_CABEZA = 3, ECHARSE_ARENA = 4, BOSTEZAR = 5, ABANICARSE = 6;
	public static final int ESP_SIESTA = 0, ESP_PECHO = 1;
	private @Nullable ElefanteMarino rival;
	private int duelo;

	public ElefanteMarino(final EntityType<? extends ElefanteMarino> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 70.0).add(Attributes.MOVEMENT_SPEED, 0.13).add(Attributes.ATTACK_DAMAGE, 9.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.9).add(Attributes.ATTACK_KNOCKBACK, 1.4).add(Attributes.ARMOR, 2.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new DueloGoal());
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_SIESTA, 600, 400, m -> !m.isInWater(), m -> {
			if (m.tickCount % 80 == 0) {
				m.llamar("bajo", 0.5F);   // ronquido
			}
		}));
	}

	public boolean enDuelo() { return this.duelo > 0; }

	/** Los dos se plantan cara a cara. */
	public void retar(final ElefanteMarino otro) {
		this.rival = otro;
		otro.rival = this;
		this.duelo = otro.duelo = 104;
		this.terminarAccion();
		otro.terminarAccion();
	}

	private final class DueloGoal extends Goal {
		DueloGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override public boolean canUse() { return ElefanteMarino.this.duelo > 0 && ElefanteMarino.this.rival != null; }
		@Override public boolean canContinueToUse() { return this.canUse() && ElefanteMarino.this.rival.isAlive() && ElefanteMarino.this.getTarget() == null; }
		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			ElefanteMarino yo = ElefanteMarino.this;
			int t = 104 - yo.duelo;
			double d = yo.distanceTo(yo.rival), justo = yo.getBbWidth() + 0.5;
			yo.getLookControl().setLookAt(yo.rival, 30F, 30F);
			if (d > justo + 0.6 && t % 10 == 0) {
				yo.getNavigation().moveTo(yo.rival, 1.2);
			} else if (d <= justo + 0.6) {
				yo.getNavigation().stop();
				yo.lookAt(yo.rival, 12F, 30F);
			}
			if (t == 20 || t == 62) {
				yo.animacionEspecial(ESP_PECHO);
				yo.llamar("grito", 0.9F);
			}
			if (t == 34 || t == 54 || t == 76 || t == 96) {   // el choque
				yo.playSound(SoundEvents.PLAYER_ATTACK_KNOCKBACK, 0.8F, 0.5F);
				Vec3 a = yo.position().subtract(yo.rival.position()).multiply(1, 0, 1).normalize().scale(0.12);
				yo.push(a.x, 0.02, a.z);
			}
			yo.duelo--;
		}

		@Override
		public void stop() {
			ElefanteMarino.this.duelo = 0;
			ElefanteMarino.this.rival = null;
		}
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24) {
			this.empezarAccion(BRAMAR, 80);
		} else if (dado < 40) {
			this.empezarAccion(RASCARSE, 100);
		} else if (dado < 54) {
			this.empezarAccion(SACUDIR_CABEZA, 62);
		} else if (dado < 74) {
			this.empezarAccion(ECHARSE_ARENA, 112);
		} else if (dado < 88) {
			this.empezarAccion(BOSTEZAR, 90);
		} else {
			this.empezarAccion(ABANICARSE, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == BRAMAR && (pasados == 5 || pasados == 41)) {
			this.llamar("grito", 0.8F);
		}
		if (accion == ECHARSE_ARENA && pasados % 24 == 12) {
			this.playSound(SoundEvents.SAND_BREAK, 0.5F, 0.8F);
			BlockState suelo = level.getBlockState(this.blockPosition().below());
			if (!suelo.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, suelo), this.getX() + this.getLookAngle().x * -0.4, this.getY() + 1.3, this.getZ() + this.getLookAngle().z * -0.4, 8, 0.2, 0.05, 0.2, 0.05);
			}
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 44 ? 0 : dado < 70 ? 1 : dado < 93 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 0.92; case 2 -> 1.05; case 3 -> 0.85; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.tickCount % 200 == 0 && this.duelo <= 0 && !this.isBaby() && this.getTarget() == null && !this.isInWater() && this.random.nextInt(3) == 0) {
			for (ElefanteMarino o : Util.cerca(this, ElefanteMarino.class, 7)) {
				if (!o.isBaby() && !o.enDuelo() && !o.isInWater() && o.getTarget() == null) {
					this.retar(o);
					break;
				}
			}
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
