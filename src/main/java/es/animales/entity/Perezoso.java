package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Perezoso: pacífico y lentísimo. Busca un sitio bajo las hojas, trepa muy despacio y se queda colgado boca abajo
 * horas y horas. A veces baja al suelo.
 */
public class Perezoso extends AnimalBase {
	private static final EntityDataAccessor<Boolean> DATA_COLGADO = SynchedEntityData.defineId(Perezoso.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PANDA_AMBIENT, SoundEvents.PANDA_HURT, SoundEvents.PANDA_DEATH,
		SoundEvents.PANDA_STEP, 0.7F, 0.05F);
	private int tiempoColgado;

	public Perezoso(final EntityType<? extends Perezoso> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.07);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadHuida() { return 2.5; }
	@Override public int getAmbientSoundInterval() { return 600; }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_COLGADO, false);
	}

	public boolean colgado() { return this.entityData.get(DATA_COLGADO); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new TreparGoal());
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == 1 ? 1.15 : this.variante() == 2 ? 0.8 : this.variante() == 3 ? 1.05 : 1.0;
		net.minecraft.world.entity.ai.attributes.AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
		if (this.colgado()) {
			this.setDeltaMovement(Vec3.ZERO);
			BlockPos arriba = BlockPos.containing(this.getX(), this.getBoundingBox().maxY + 0.2, this.getZ());
			boolean techo = level.getBlockState(arriba).is(BlockTags.LEAVES) || level.getBlockState(arriba).is(BlockTags.LOGS);
			if (!techo || ++this.tiempoColgado > 6000 && this.random.nextInt(200) == 0) {
				this.soltar();
			}
		} else if (this.isNoGravity()) {
			this.setNoGravity(false);   // tras cargar la partida
		}
	}

	private void soltar() {
		this.entityData.set(DATA_COLGADO, false);
		this.setNoGravity(false);
		this.tiempoColgado = 0;
	}

	@Override
	public boolean hurt(final DamageSource source, final float damage) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, damage);
		}
		if (this.colgado()) {
			this.soltar();
		}
		return super.hurt(source, damage);
	}

	@Override
	public boolean causeFallDamage(final double fallDistance, final float multiplier, final DamageSource source) {
		return false;   // se deja caer sin hacerse daño
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.colgado();
	}

	@Override
	protected float objetivoValor(final int i) {
		return i == 1 && this.colgado() ? 1.0F : 0.0F;
	}

	// ---- acciones propias (generadas por tools/gen/acciones.py) ----
	public static final int MIRAR_ARRIBA = 1, ESTIRAR_BRAZO = 2, RASCARSE = 3, BOSTEZAR = 4, OLFATEAR = 5, SACUDIR_CABEZA = 6;

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		if (dado < 24 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()) {
			this.empezarAccion(MIRAR_ARRIBA, 140);
		} else if (dado >= 24 && dado < 44 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()) {
			this.empezarAccion(ESTIRAR_BRAZO, 160);
		} else if (dado >= 44 && dado < 60 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()) {
			this.empezarAccion(RASCARSE, 130);
		} else if (dado >= 60 && dado < 74 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()) {
			this.empezarAccion(BOSTEZAR, 120);
		} else if (dado >= 74 && dado < 92 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()) {
			this.empezarAccion(OLFATEAR, 120);
		} else if (dado >= 92 && dado < 102 && this.onGround() && this.getTarget() == null && !this.isInWater() && !this.colgado()) {
			this.empezarAccion(SACUDIR_CABEZA, 70);
		}
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
	}

	@Override public int variantes() { return 4; }
	@Override protected int elegirVariante() { int dado = this.random.nextInt(100); return dado < 45 ? 0 : dado < 72 ? 1 : dado < 90 ? 2 : 3; }

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES);
	}

	/** Si tiene hojas 2-5 bloques por encima, trepa despacio hasta tocarlas y se cuelga. */
	private class TreparGoal extends Goal {
		private int subiendo;

		TreparGoal() { this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP)); }

		@Override
		public boolean canUse() {
			if (Perezoso.this.colgado() || Perezoso.this.isBaby() || !Perezoso.this.onGround() || Perezoso.this.random.nextInt(150) != 0) {
				return false;
			}
			for (int dy = 2; dy <= 5; dy++) {
				BlockPos p = Perezoso.this.blockPosition().above(dy);
				if (Perezoso.this.level().getBlockState(p).is(BlockTags.LEAVES)) {
					for (int k = 1; k < dy; k++) {
						if (!Perezoso.this.level().getBlockState(Perezoso.this.blockPosition().above(k)).isAir()) {
							return false;
						}
					}
					return true;
				}
			}
			return false;
		}

		@Override
		public void start() {
			this.subiendo = 0;
			Perezoso.this.getNavigation().stop();
			Perezoso.this.setNoGravity(true);
		}

		@Override
		public boolean canContinueToUse() {
			return !Perezoso.this.colgado() && this.subiendo < 200 && Perezoso.this.hurtTime == 0;
		}

		@Override
		public void stop() {
			if (!Perezoso.this.colgado()) {
				Perezoso.this.setNoGravity(false);
			}
		}

		@Override
		public void tick() {
			this.subiendo++;
			Perezoso.this.setDeltaMovement(0, 0.03, 0);
			BlockPos arriba = BlockPos.containing(Perezoso.this.getX(), Perezoso.this.getBoundingBox().maxY + 0.1, Perezoso.this.getZ());
			if (Perezoso.this.level().getBlockState(arriba).is(BlockTags.LEAVES)) {
				Perezoso.this.entityData.set(DATA_COLGADO, true);
				Perezoso.this.setDeltaMovement(Vec3.ZERO);
			}
		}
	}
}
