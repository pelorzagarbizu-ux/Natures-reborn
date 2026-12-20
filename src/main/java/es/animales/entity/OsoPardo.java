package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/** Oso pardo: agresivo. Al verte se alza sobre las patas traseras y ruge; luego carga y da zarpazos que empujan lejos. */
public class OsoPardo extends AnimalBase {
	public static final int ESP_ALZARSE = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.POLAR_BEAR_AMBIENT, SoundEvents.POLAR_BEAR_HURT, SoundEvents.POLAR_BEAR_DEATH,
		SoundEvents.POLAR_BEAR_STEP, 0.8F, 0.2F);
	private int alzado;

	// acciones propias
	public static final int RASCARSE = 1, ESCARBAR = 2, PESCAR = 3, SENTARSE = 4;

	public OsoPardo(final EntityType<? extends OsoPardo> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 40.0).add(Attributes.MOVEMENT_SPEED, 0.26)
			.add(Attributes.ATTACK_DAMAGE, 8.0).add(Attributes.ATTACK_KNOCKBACK, 1.5).add(Attributes.FOLLOW_RANGE, 20.0)
			.add(Attributes.KNOCKBACK_RESISTANCE, 0.5);
	}

	/** 0 pardo europeo, 1 grizzly (puntas plateadas), 2 rubio. */
	@Override public int variantes() { return 3; }

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		// si tiene un árbol o agua al lado, aprovecha
		Direction arbol = cerca(level, true);
		Direction agua = cerca(level, false);
		int dado = this.random.nextInt(100);
		if (agua != null && !this.isBaby() && dado < 70) {
			this.mirarHacia(agua);
			this.empezarAccion(PESCAR, 160);
		} else if (arbol != null && dado < 75) {
			this.mirarHacia(arbol.getOpposite());   // de espaldas al tronco
			this.empezarAccion(RASCARSE, 100);
		} else if (dado < 45 && suelo(level)) {
			this.empezarAccion(ESCARBAR, 90);
		} else if (dado < 70) {
			this.empezarAccion(SENTARSE, 160);
		}
	}

	private Direction cerca(final ServerLevel level, final boolean tronco) {
		for (Direction d : Direction.Plane.HORIZONTAL) {
			for (int i = 1; i <= 2; i++) {
				BlockPos p = this.blockPosition().relative(d, i);
				if (tronco ? level.getBlockState(p.above()).is(BlockTags.LOGS)
						: level.getFluidState(p.below()).is(FluidTags.WATER) || level.getFluidState(p).is(FluidTags.WATER)) {
					return d;
				}
			}
		}
		return null;
	}

	private boolean suelo(final ServerLevel level) {
		BlockState b = level.getBlockState(this.blockPosition().below());
		return b.is(Blocks.GRASS_BLOCK) || b.is(Blocks.DIRT) || b.is(Blocks.PODZOL) || b.is(Blocks.COARSE_DIRT) || b.is(Blocks.MOSS_BLOCK);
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
		double x = this.getX() - Math.sin(a) * 1.3, z = this.getZ() + Math.cos(a) * 1.3;
		if (accion == ESCARBAR && pasados % 7 == 0) {
			BlockState b = level.getBlockState(this.blockPosition().below());
			if (!b.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, b), x, this.getY() + 0.1, z, 10, 0.2, 0.05, 0.2, 0.1);
				this.playSound(b.getSoundType().getHitSound(), 0.7F, 0.8F);
			}
		} else if (accion == PESCAR && pasados % 40 == 32) {
			level.sendParticles(ParticleTypes.SPLASH, x, this.getY() + 0.2, z, 30, 0.35, 0.1, 0.35, 0.2);
			this.playSound(SoundEvents.GENERIC_SPLASH, 0.6F, 1.1F);
		} else if (accion == RASCARSE && pasados % 23 == 5) {
			this.playSound(SoundEvents.POLAR_BEAR_AMBIENT, 0.5F, 1.1F);
		} else if (accion == SENTARSE && pasados % 100 == 10) {
			this.playSound(SoundEvents.POLAR_BEAR_AMBIENT, 0.6F, 0.5F);
		}
	}

	@Override public Caracter caracter() { return Caracter.AGRESIVO; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected double velocidadAtaque() { return 1.35; }

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.alzado = 40;
		this.animacionEspecial(ESP_ALZARSE);
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 1.8F, 0.75F);
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		if (this.alzado > 0) {
			this.alzado--;
			this.getNavigation().stop();
		}
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		this.playSound(SoundEvents.POLAR_BEAR_WARNING, 0.8F, 1.0F);
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.SALMON) || s.is(Items.SWEET_BERRIES) || s.is(Items.HONEY_BOTTLE);
	}
}
