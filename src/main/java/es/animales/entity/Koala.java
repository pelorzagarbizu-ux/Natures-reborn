package es.animales.entity;

import java.util.EnumSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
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

/** Koala: pacífico y dormilón. Trepa a los troncos, se queda abrazado y duerme casi todo el día. */
public class Koala extends AnimalBase {
	private static final EntityDataAccessor<Boolean> DATA_ABRAZADO = SynchedEntityData.defineId(Koala.class, EntityDataSerializers.BOOLEAN);
	private static final EntityDataAccessor<Boolean> DATA_DURMIENDO = SynchedEntityData.defineId(Koala.class, EntityDataSerializers.BOOLEAN);
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.PANDA_AMBIENT, SoundEvents.PANDA_HURT, SoundEvents.PANDA_DEATH,
		SoundEvents.PANDA_STEP, 1.25F, 0.1F);

	public Koala(final EntityType<? extends Koala> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 12.0).add(Attributes.MOVEMENT_SPEED, 0.15);
	}

	@Override public Caracter caracter() { return Caracter.PACIFICO; }
	@Override public Sonidos sonidos() { return SONIDOS; }

	@Override
	protected void defineSynchedData(final SynchedEntityData.Builder b) {
		super.defineSynchedData(b);
		b.define(DATA_ABRAZADO, false);
		b.define(DATA_DURMIENDO, false);
	}

	public boolean abrazado() { return this.entityData.get(DATA_ABRAZADO); }
	public boolean durmiendo() { return this.entityData.get(DATA_DURMIENDO); }

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new TreparGoal());
	}

	@Override
	protected void customServerAiStep(final ServerLevel level) {
		super.customServerAiStep(level);
		// de día casi siempre duerme; de noche se despierta
		boolean dia = level.getSkyDarken() < 4;
		if (!this.durmiendo() && dia && this.getTarget() == null && this.random.nextInt(this.abrazado() ? 60 : 400) == 0) {
			this.entityData.set(DATA_DURMIENDO, true);
		} else if (this.durmiendo() && (!dia || this.random.nextInt(2400) == 0)) {
			this.entityData.set(DATA_DURMIENDO, false);
		}
		if (this.durmiendo() && this.tickCount % 40 == 0) {
			level.sendParticles(ParticleTypes.WHITE_SMOKE, this.getX(), this.getY() + 0.9, this.getZ(), 1, 0.1, 0.1, 0.1, 0.0);
		}
		// tras cargar la partida no recuerda que estaba abrazado: que no se quede flotando
		if (!this.abrazado() && this.isNoGravity()) {
			this.setNoGravity(false);
		}
		if (this.abrazado()) {
			this.setDeltaMovement(Vec3.ZERO);
			if (!this.tocaTronco()) {
				this.soltar();
			}
		}
	}

	private boolean tocaTronco() {
		for (Direction d : Direction.Plane.HORIZONTAL) {
			if (this.level().getBlockState(this.blockPosition().relative(d)).is(BlockTags.LOGS)) {
				return true;
			}
		}
		return false;
	}

	private void soltar() {
		this.entityData.set(DATA_ABRAZADO, false);
		this.setNoGravity(false);
	}

	@Override
	public boolean hurtServer(final ServerLevel level, final DamageSource source, final float damage) {
		this.entityData.set(DATA_DURMIENDO, false);
		if (this.abrazado()) {
			this.soltar();
		}
		return super.hurtServer(level, source, damage);
	}

	@Override
	public boolean isImmobile() {
		return super.isImmobile() || this.durmiendo() || this.abrazado();
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.durmiendo() ? 1.0F : 0.0F;
			case 2 -> this.abrazado() ? 1.0F : 0.0F;
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(ItemTags.LEAVES);
	}

	/** Busca un tronco cerca, va hasta él y trepa uno o dos bloques. */
	private class TreparGoal extends Goal {
		private BlockPos tronco;
		private int subiendo;

		TreparGoal() {
			this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP));
		}

		@Override
		public boolean canUse() {
			if (Koala.this.abrazado() || Koala.this.isBaby() || Koala.this.random.nextInt(200) != 0) {
				return false;
			}
			BlockPos base = Koala.this.blockPosition();
			for (BlockPos p : BlockPos.betweenClosed(base.offset(-6, -1, -6), base.offset(6, 1, 6))) {
				if (Koala.this.level().getBlockState(p).is(BlockTags.LOGS) && Koala.this.level().getBlockState(p.above()).is(BlockTags.LOGS)) {
					this.tronco = p.immutable();
					return true;
				}
			}
			return false;
		}

		@Override
		public void start() {
			this.subiendo = 0;
			Koala.this.getNavigation().moveTo(this.tronco.getX() + 0.5, this.tronco.getY(), this.tronco.getZ() + 0.5, 1.0);
		}

		@Override
		public boolean canContinueToUse() {
			return !Koala.this.abrazado() && this.subiendo < 60 && Koala.this.hurtTime == 0;
		}

		@Override
		public void tick() {
			Vec3 centro = Vec3.atBottomCenterOf(this.tronco);
			double dist = Koala.this.position().subtract(centro).horizontalDistance();
			if (dist < 1.3 || this.subiendo > 0) {
				this.subiendo++;
				Koala.this.getNavigation().stop();
				Koala.this.getLookControl().setLookAt(centro.x, Koala.this.getEyeY(), centro.z);
				Koala.this.setDeltaMovement(0, 0.08, 0);
				if (this.subiendo > 22 || !Koala.this.level().getBlockState(Koala.this.blockPosition().above()).isAir() && this.subiendo > 6) {
					Koala.this.entityData.set(DATA_ABRAZADO, true);
					Koala.this.setNoGravity(true);
					Koala.this.playSound(SoundEvents.PANDA_EAT, 0.5F, 1.4F);
				}
			} else if (Koala.this.getNavigation().isDone()) {
				Koala.this.getNavigation().moveTo(centro.x, centro.y, centro.z, 1.0);
			}
		}
	}

	// guarda si estaba abrazado al tronco o dormido
	@Override
	protected void guardarPropio(final net.minecraft.world.level.storage.ValueOutput out) {
		out.putBoolean("abrazado", this.abrazado());
		out.putBoolean("durmiendo", this.durmiendo());
	}

	@Override
	protected void leerPropio(final net.minecraft.world.level.storage.ValueInput in) {
		this.entityData.set(DATA_ABRAZADO, in.getBooleanOr("abrazado", false));
		this.entityData.set(DATA_DURMIENDO, in.getBooleanOr("durmiendo", false));
	}
}
