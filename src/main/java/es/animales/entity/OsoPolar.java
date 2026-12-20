package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * Oso polar: el mayor carnívoro de tierra. Nada muy bien y caza focas y peces. Neutral con el jugador,
 * pero una osa con crías ataca si te acercas. Cuando se enfada se levanta sobre las patas traseras y ruge.
 */
public class OsoPolar extends AnimalBase {
	public static final int ESP_RUGIR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.8F, 0.1F);
	private int erguido;

	// acciones propias
	public static final int ACECHAR = 1, ROMPER_HIELO = 2, REVOLCARSE = 3, OLFATEAR = 4;

	public OsoPolar(final EntityType<? extends OsoPolar> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 50.0).add(Attributes.MOVEMENT_SPEED, 0.26)
			.add(Attributes.ATTACK_DAMAGE, 8.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.5).add(Attributes.FOLLOW_RANGE, 24.0)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	/** 0 blanco, 1 amarillento (manchado de verano), 2 híbrido de polar y grizzly (raro). */
	@Override public int variantes() { return 3; }
	@Override protected int elegirVariante() { return this.random.nextInt(12) == 0 ? 2 : this.random.nextInt(2); }

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		Direction agujero = agua(level);
		boolean nieve = sobreNieve(level);
		if (agujero != null && !this.isBaby() && dado < 55) {
			this.mirarHacia(agujero);
			this.empezarAccion(ACECHAR, 300);
		} else if (nieve && dado < 45) {
			this.empezarAccion(REVOLCARSE, 110);
		} else if (nieve && !this.isBaby() && dado < 75) {
			this.empezarAccion(ROMPER_HIELO, 90);
		} else if (dado < 85) {
			this.empezarAccion(OLFATEAR, 80);
		}
	}

	/** Agua al lado, en el suelo: su agujero de foca. */
	private Direction agua(final ServerLevel level) {
		for (Direction d : Direction.Plane.HORIZONTAL) {
			for (int i = 1; i <= 2; i++) {
				BlockPos p = this.blockPosition().relative(d, i);
				if (level.getFluidState(p.below()).is(FluidTags.WATER)) {
					return d;
				}
			}
		}
		return null;
	}

	private boolean sobreNieve(final ServerLevel level) {
		BlockState abajo = level.getBlockState(this.blockPosition().below());
		return level.getBlockState(this.blockPosition()).is(Blocks.SNOW) || abajo.is(Blocks.SNOW_BLOCK)
			|| abajo.is(Blocks.POWDER_SNOW) || abajo.is(BlockTags.ICE);
	}

	private void mirarHacia(final Direction d) {
		float giro = d.toYRot();
		this.setYRot(giro);
		this.yBodyRot = giro;
		this.yHeadRot = giro;
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		double a = this.yBodyRot * (Math.PI / 180.0);
		double x = this.getX() - Math.sin(a) * 1.4, z = this.getZ() + Math.cos(a) * 1.4;
		if (accion == ACECHAR && pasados % 100 == 90) {   // el zarpazo al agujero
			level.sendParticles(ParticleTypes.SPLASH, x, this.getY() + 0.1, z, 25, 0.3, 0.1, 0.3, 0.2);
			this.playSound(SoundEvents.GENERIC_SPLASH, 0.6F, 0.9F);
		} else if (accion == ROMPER_HIELO && pasados % 30 == 24) {
			level.sendParticles(ParticleTypes.SNOWFLAKE, x, this.getY() + 0.2, z, 35, 0.6, 0.1, 0.6, 0.12);
			this.playSound(SoundEvents.SNOW_BREAK, 1.4F, 0.6F);
		} else if (accion == REVOLCARSE && pasados % 12 == 6) {
			level.sendParticles(ParticleTypes.SNOWFLAKE, this.getX(), this.getY() + 0.2, this.getZ(), 12, 0.7, 0.1, 0.7, 0.05);
			this.playSound(SoundEvents.SNOW_BREAK, 0.5F, 1.1F);
		} else if (accion == OLFATEAR && pasados % 25 == 10) {
			this.playSound(SoundEvents.FOX_SNIFF, 0.8F, 0.6F);
		}
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean anfibio() { return true; }
	@Override public int getMaxAirSupply() { return 1200; }

	@Override
	protected void objetivosPropios() {
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Foca.class, 40, true, false, (t) -> !this.isBaby()));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, AbstractFish.class, 40, true, false, (t) -> this.isInWater()));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, net.minecraft.world.entity.player.Player.class, 10, true, false,
			(t) -> !this.isBaby() && !Util.cerca(this, OsoPolar.class, 8).stream().filter(o -> o.isBaby()).toList().isEmpty()));
	}

	@Override
	public boolean hurt(final DamageSource source, final float amount) {
		if (!(this.level() instanceof ServerLevel level)) {
			return super.hurt(source, amount);
		}
		boolean r = super.hurt(source, amount);
		if (r && this.erguido == 0 && !this.isInWater()) {
			this.erguido = 40;
			this.animacionEspecial(ESP_RUGIR);
			this.playSound(SoundEvents.POLAR_BEAR_WARNING, 1.5F, 0.8F);
		}
		return r;
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		if (this.erguido > 0) {
			this.erguido--;
		}
	}

	@Override
	protected float objetivoValor(final int i) {
		return switch (i) {
			case 1 -> this.erguido > 0 ? 1.0F : 0.0F;   // de pie
			case 2 -> this.isInWater() ? 1.0F : 0.0F;   // nadando
			default -> 0.0F;
		};
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SALMON) || s.is(Items.COD) || s.is(es.animales.ModItems.PESCADO_ASADO);
	}
}
