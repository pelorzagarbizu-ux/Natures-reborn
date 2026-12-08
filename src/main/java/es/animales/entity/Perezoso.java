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
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 14.0).add(Attributes.MOVEMENT_SPEED, 0.07);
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
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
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
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		if (this.colgado()) {
			this.soltar();
		}
		return super.hurtServer(level, source, damage);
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
