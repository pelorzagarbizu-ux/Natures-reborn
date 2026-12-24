package es.animales.entity;

import java.util.Comparator;
import java.util.EnumSet;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * Rape abisal: espera quieto en la oscuridad con el farol encendido. Los peces van a ver qué es. Y ya no vuelven.
 */
public class RapeAbisal extends AnimalBase {
	private static final Sonidos SONIDOS = new Sonidos(null, SoundEvents.COD_HURT, SoundEvents.COD_DEATH, null, 0.5F, 0.0F);
	public static final int AGITAR_FAROL = 1, BOSTEZAR = 2, CASTANETEAR = 3, POSARSE = 4, MIRAR_LUZ = 5;
	public static final int ESP_BOCADO = 0;
	private int saciado = 200, paciencia;

	public RapeAbisal(final EntityType<? extends RapeAbisal> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 10.0).add(Attributes.MOVEMENT_SPEED, 0.5).add(Attributes.ATTACK_DAMAGE, 4.0);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean acuatico() { return true; }

	/** Para las pruebas: con el estómago vacío. */
	public void hambriento() { this.saciado = 0; }

	public boolean pescando() { return this.paciencia > 0; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(3, new FarolGoal());
	}

	@Override
	protected float objetivoValor(final int i) { return i == 1 && this.getTarget() != null || i == 2 && this.pescando() ? 1.0F : 0.0F; }

	/** Donde está el farol: un poco por delante de los ojos. */
	private Vec3 farol() { return this.position().add(Vec3.directionFromRotation(0, this.yBodyRot).scale(0.7)).add(0, 0.7, 0); }

	/** Se para, menea el farol, los peces se acercan solos y zas. */
	private final class FarolGoal extends Goal {
		private @Nullable AbstractFish pez;

		FarolGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK)); }

		@Override
		public boolean canUse() {
			RapeAbisal yo = RapeAbisal.this;
			if (yo.saciado > 0 || yo.isBaby() || yo.getTarget() != null || !yo.isInWater() || yo.random.nextInt(10) != 0) {
				return false;
			}
			this.pez = yo.level().getEntitiesOfClass(AbstractFish.class, yo.getBoundingBox().inflate(10), f -> f.isAlive() && f.getBbWidth() < 0.9F && yo.hasLineOfSight(f))
				.stream().min(Comparator.comparingDouble(yo::distanceToSqr)).orElse(null);
			return this.pez != null;
		}

		@Override
		public void start() {
			RapeAbisal.this.terminarAccion();
			RapeAbisal.this.paciencia = 400;
			RapeAbisal.this.getNavigation().stop();
		}

		@Override public boolean canContinueToUse() { return RapeAbisal.this.paciencia > 0 && this.pez != null && this.pez.isAlive() && RapeAbisal.this.getTarget() == null && RapeAbisal.this.isInWater(); }

		@Override public boolean requiresUpdateEveryTick() { return true; }

		@Override
		public void tick() {
			RapeAbisal yo = RapeAbisal.this;
			yo.paciencia--;
			yo.setDeltaMovement(yo.getDeltaMovement().scale(0.8));
			Vec3 d = this.pez.position().subtract(yo.position());
			yo.setYRot(Mth.rotLerp(0.2F, yo.getYRot(), (float) (Mth.atan2(d.z, d.x) * Mth.RAD_TO_DEG) - 90F));
			yo.yBodyRot = yo.getYRot();
			yo.setYHeadRot(yo.getYRot());
			Vec3 luz = yo.farol();
			if (yo.tickCount % 5 == 0) {   // hipnotizado, el pez va derecho a la luz
				this.pez.getNavigation().moveTo(luz.x, luz.y, luz.z, 1.2);
				this.pez.setDeltaMovement(this.pez.getDeltaMovement().add(luz.subtract(this.pez.position()).normalize().scale(0.05)));
			}
			if (yo.distanceToSqr(this.pez) < 2.2 && yo.level() instanceof ServerLevel sl) {
				yo.animacionEspecial(ESP_BOCADO);
				yo.playSound(SoundEvents.GENERIC_EAT.value(), 0.7F, 0.6F);
				sl.sendParticles(ParticleTypes.BUBBLE, this.pez.getX(), this.pez.getY(), this.pez.getZ(), 12, 0.2, 0.2, 0.2, 0.05);
				this.pez.hurtServer(sl, yo.damageSources().mobAttack(yo), 20.0F);
				yo.saciado = 1800 + yo.random.nextInt(2400);
				yo.heal(4.0F);
				yo.paciencia = 0;
			}
		}

		@Override public void stop() { RapeAbisal.this.paciencia = 0; }
	}

	// ---- acciones propias ----
	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 28) {
			this.empezarAccion(AGITAR_FAROL, 130);
		} else if (dado < 44) {
			this.empezarAccion(BOSTEZAR, 74);
		} else if (dado < 62) {
			this.empezarAccion(CASTANETEAR, 72);
		} else if (dado < 82) {
			this.empezarAccion(POSARSE, 120);
		} else {
			this.empezarAccion(MIRAR_LUZ, 100);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == CASTANETEAR && pasados > 8 && pasados < 62 && pasados % 7 == 0) {
			this.playSound(SoundEvents.TRIPWIRE_CLICK_ON, 0.2F, 0.7F);
		}
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 48 ? 0 : dado < 74 ? 1 : dado < 95 ? 2 : 3; }

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		double talla = switch (this.variante()) { case 1 -> 1.05; case 2 -> 0.85; case 3 -> 0.9; default -> 1.0; };
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.saciado > 0) {
			this.saciado--;
		}
		if (this.tickCount % 30 == 0 && this.isInWater()) {
			Vec3 luz = this.farol();
			level.sendParticles(ParticleTypes.GLOW, luz.x, luz.y, luz.z, 1, 0.05, 0.05, 0.05, 0);
		}
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.FISHES);
	}
}
