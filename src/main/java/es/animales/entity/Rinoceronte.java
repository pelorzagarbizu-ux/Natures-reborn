package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Rinoceronte: neutral y de mal genio. Si le atacas, escarba el suelo, baja la cabeza y carga en línea recta:
 * no frena hasta chocar o recorrer un buen trecho. El golpe de la carga es brutal.
 */
public class Rinoceronte extends AnimalBase {
	public static final int ESP_ESCARBAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.HOGLIN_AMBIENT, SoundEvents.HOGLIN_HURT, SoundEvents.HOGLIN_DEATH,
		SoundEvents.HOGLIN_STEP, 0.6F, 0.3F);
	private int cargando;
	private Vec3 direccion = Vec3.ZERO;

	public Rinoceronte(final EntityType<? extends Rinoceronte> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 60.0).add(Attributes.MOVEMENT_SPEED, 0.22)
			.add(Attributes.ATTACK_DAMAGE, 8.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.8).add(Attributes.ATTACK_KNOCKBACK, 2.0)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	public boolean cargandoAhora() { return this.cargando > 0; }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(1, new CargaGoal());
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.getTarget() != null ? 1.0F : 0.0F;   // cabeza baja
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT) || s.is(Items.HAY_BLOCK);
	}

	/** Escarba 1 s y carga en línea recta hacia donde estaba el objetivo. */
	private class CargaGoal extends Goal {
		private int fase;

		CargaGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			LivingEntity t = Rinoceronte.this.getTarget();
			return t != null && t.isAlive() && Rinoceronte.this.distanceTo(t) > 4 && Rinoceronte.this.distanceTo(t) < 18
				&& Rinoceronte.this.onGround() && Rinoceronte.this.random.nextInt(30) == 0;
		}

		@Override
		public void start() {
			this.fase = 0;
			Rinoceronte.this.getNavigation().stop();
			Rinoceronte.this.animacionEspecial(ESP_ESCARBAR);
			Rinoceronte.this.playSound(SoundEvents.RAVAGER_ROAR, 1.2F, 1.3F);
		}

		@Override
		public boolean canContinueToUse() {
			return this.fase < 80 && Rinoceronte.this.getTarget() != null;
		}

		@Override
		public void stop() {
			Rinoceronte.this.cargando = 0;
		}

		@Override
		public void tick() {
			this.fase++;
			LivingEntity t = Rinoceronte.this.getTarget();
			Rinoceronte r = Rinoceronte.this;
			if (this.fase < 20) {
				r.getLookControl().setLookAt(t);
				if (r.level() instanceof ServerLevel sl && this.fase % 4 == 0) {
					sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, sl.getBlockState(r.blockPosition().below())),
						r.getX(), r.getY() + 0.1, r.getZ(), 6, 0.4, 0.1, 0.4, 0.1);
				}
				if (this.fase == 19) {
					r.direccion = t.position().subtract(r.position()).multiply(1, 0, 1).normalize();
					r.cargando = 60;
				}
				return;
			}
			if (r.cargando <= 0) {
				this.fase = 999;
				return;
			}
			r.cargando--;
			r.setYRot((float) (Math.atan2(r.direccion.z, r.direccion.x) * 180 / Math.PI) - 90F);
			r.yBodyRot = r.getYRot();
			r.setDeltaMovement(r.direccion.x * 0.55, r.getDeltaMovement().y, r.direccion.z * 0.55);
			if (r.level() instanceof ServerLevel sl) {
				for (LivingEntity e : sl.getEntitiesOfClass(LivingEntity.class, r.getBoundingBox().inflate(0.4), e -> e != r && !(e instanceof Rinoceronte))) {
					e.hurtServer(sl, r.damageSources().mobAttack(r), 12.0F);
					e.push(r.direccion.x * 1.8, 0.0, r.direccion.z * 1.8);
					e.push(0, 0.5, 0);
					r.cargando = 0;
				}
				if (r.horizontalCollision) {   // se estrella: se queda aturdido
					r.playSound(SoundEvents.RAVAGER_STUNNED, 1.0F, 1.2F);
					r.cargando = 0;
				}
			}
		}
	}
}
