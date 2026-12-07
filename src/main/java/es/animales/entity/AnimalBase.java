package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

/**
 * Base común de los animales del mod: carácter (pacífico, neutral o agresivo), sonidos,
 * comida para criar, animación de ataque y hasta tres animaciones especiales propias.
 * Cada animal concreto añade encima su aspecto y su comportamiento particular.
 */
public abstract class AnimalBase extends Animal {
	public enum Caracter { PACIFICO, NEUTRAL, AGRESIVO }

	/** Sonidos del juego elegidos para cada animal, con su tono. */
	public record Sonidos(@Nullable SoundEvent ambiente, SoundEvent herido, SoundEvent muerte,
			@Nullable SoundEvent paso, float tono, float volumenPaso) {}

	public static final byte EVENTO_ATAQUE = 4;
	public static final byte EVENTO_ESPECIAL_0 = 60;

	public final AnimationState ataque = new AnimationState();
	public final AnimationState[] especial = { new AnimationState(), new AnimationState(), new AnimationState() };

	protected AnimalBase(final EntityType<? extends AnimalBase> type, final Level level) {
		super(type, level);
	}

	public abstract Caracter caracter();

	public abstract Sonidos sonidos();

	/** Velocidad al perseguir a su presa. */
	protected double velocidadAtaque() { return 1.2; }

	/** Velocidad al huir (solo pacíficos). */
	protected double velocidadHuida() { return 1.6; }

	/** Si al ser atacado avisa a los de su especie cercanos (manadas). */
	protected boolean defiendeEnGrupo() { return false; }

	/** Condición extra para que un agresivo vaya a por un jugador (p. ej. solo de noche). */
	protected boolean quiereCazar(final LivingEntity objetivo, final ServerLevel level) { return true; }

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		if (this.caracter() == Caracter.PACIFICO) {
			this.goalSelector.addGoal(1, new PanicGoal(this, this.velocidadHuida()));
		} else {
			this.goalSelector.addGoal(2, new MeleeAttackGoal(this, this.velocidadAtaque(), true));
			HurtByTargetGoal defensa = new HurtByTargetGoal(this);
			this.targetSelector.addGoal(1, this.defiendeEnGrupo() ? defensa.setAlertOthers() : defensa);
		}
		if (this.caracter() == Caracter.AGRESIVO) {
			this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false,
				(objetivo, level) -> level.getDifficulty() != Difficulty.PEACEFUL && !this.isBaby() && this.quiereCazar(objetivo, level)));
		}
		this.goalSelector.addGoal(3, new BreedGoal(this, 1.0));
		this.goalSelector.addGoal(4, new TemptGoal(this, 1.1, this::isFood, false));
		this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.1));
		this.objetivosPropios();
		this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
		this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
	}

	/** Para añadir objetivos propios del animal (prioridad 1-6). */
	protected void objetivosPropios() {}

	@Override
	public void tick() {
		super.tick();
		// en pacífico los agresivos se calman
		if (!this.level().isClientSide() && this.caracter() == Caracter.AGRESIVO
				&& this.level().getDifficulty() == Difficulty.PEACEFUL && this.getTarget() instanceof Player) {
			this.setTarget(null);
		}
	}

	@Override
	public boolean doHurtTarget(final ServerLevel level, final Entity target) {
		boolean golpe = super.doHurtTarget(level, target);
		if (golpe) {
			level.broadcastEntityEvent(this, EVENTO_ATAQUE);
			if (target instanceof LivingEntity vivo) {
				this.alGolpear(level, vivo);
			}
		}
		return golpe;
	}

	/** Efectos extra del mordisco o zarpazo (veneno, empujón...). */
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {}

	/** Lanza la animación especial i en todos los clientes. */
	public void animacionEspecial(final int i) {
		this.level().broadcastEntityEvent(this, (byte) (EVENTO_ESPECIAL_0 + i));
	}

	@Override
	public void handleEntityEvent(final byte id) {
		if (id == EVENTO_ATAQUE) {
			this.ataque.start(this.tickCount);
		} else if (id >= EVENTO_ESPECIAL_0 && id < EVENTO_ESPECIAL_0 + this.especial.length) {
			this.especial[id - EVENTO_ESPECIAL_0].start(this.tickCount);
		} else {
			super.handleEntityEvent(id);
		}
	}

	/** Valores sueltos que el modelo usa para animar (0..3). Se leen en el cliente. */
	public float valorRender(final int i, final float partialTicks) { return 0.0F; }

	@SuppressWarnings("unchecked")
	@Override
	public @Nullable AgeableMob getBreedOffspring(final ServerLevel level, final AgeableMob partner) {
		return ((EntityType<? extends AgeableMob>) this.getType()).create(level, EntitySpawnReason.BREEDING);
	}

	@Override
	public abstract boolean isFood(ItemStack itemStack);

	// ---- sonidos ----

	@Override
	protected @Nullable SoundEvent getAmbientSound() { return this.sonidos().ambiente(); }

	@Override
	protected SoundEvent getHurtSound(final DamageSource source) { return this.sonidos().herido(); }

	@Override
	protected SoundEvent getDeathSound() { return this.sonidos().muerte(); }

	@Override
	public float getVoicePitch() {
		return super.getVoicePitch() * this.sonidos().tono() * (this.isBaby() ? 1.3F : 1.0F);
	}

	@Override
	protected void playStepSound(final BlockPos pos, final BlockState state) {
		Sonidos s = this.sonidos();
		if (s.paso() != null) {
			this.playSound(s.paso(), s.volumenPaso(), s.tono());
		} else {
			super.playStepSound(pos, state);
		}
	}
}
