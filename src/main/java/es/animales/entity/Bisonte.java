package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

/** Bisonte: neutral, en manada. Pasta (y deja la hierba comida). Si atacas a uno, la manada embiste con la cabeza baja. */
public class Bisonte extends AnimalBase {
	public static final int ESP_PASTAR = 0;
	// acciones propias
	public static final int REVOLCARSE = 1, NIEVE = 2, BRAMAR = 3, TOPETAZO = 4;
	// especies
	public static final int BOSQUE = 1, BLANCO = 3;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RAVAGER_AMBIENT, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH,
		SoundEvents.RAVAGER_STEP, 1.35F, 0.15F);

	public Bisonte(final EntityType<? extends Bisonte> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 34.0).add(Attributes.MOVEMENT_SPEED, 0.22)
			.add(Attributes.ATTACK_DAMAGE, 6.0).add(Attributes.ATTACK_KNOCKBACK, 2.2).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.55; }

	/** 0 de las llanuras, 1 de bosque (más grande), 2 europeo, 3 blanco (muy raro). */
	@Override public int variantes() { return 4; }

	@Override
	protected int elegirVariante() {
		int dado = this.random.nextInt(20);
		return dado == 0 ? BLANCO : dado < 6 ? BOSQUE : dado < 10 ? 2 : 0;
	}

	@Override
	protected void customServerAiStep() {
		super.customServerAiStep();
		final ServerLevel level = (ServerLevel) this.level();
		double talla = this.variante() == BOSQUE ? 1.1 : 1.0;
		AttributeInstance escala = this.getAttribute(Attributes.SCALE);
		if (escala != null && escala.getBaseValue() != talla) {
			escala.setBaseValue(talla);
		}
	}

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		boolean otro = !level.getEntitiesOfClass(Bisonte.class, this.getBoundingBox().inflate(4.0), b -> b != this && !b.isBaby()).isEmpty();
		if (this.hayNieve() && dado < 55) {
			this.empezarAccion(NIEVE, 140);
		} else if (dado < 30) {
			this.empezarAccion(REVOLCARSE, 100);
		} else if (dado < 55 && otro && !this.isBaby()) {
			this.empezarAccion(TOPETAZO, 80);
		} else if (dado < 75 && !this.isBaby()) {
			this.empezarAccion(BRAMAR, 50);
		}
	}

	private boolean hayNieve() {
		BlockPos b = this.blockPosition();
		return this.level().getBlockState(b).is(Blocks.SNOW) || this.level().getBlockState(b.below()).is(Blocks.SNOW_BLOCK);
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		if (accion == REVOLCARSE && pasados % 6 == 0) {
			level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()),
				this.getX(), this.getY() + 0.2, this.getZ(), 12, 0.8, 0.2, 0.8, 0.15);
			if (pasados % 24 == 0) {
				this.playSound(SoundEvents.GRAVEL_BREAK, 0.8F, 0.6F);
			}
		} else if (accion == NIEVE && pasados % 8 == 0) {
			double a = this.yBodyRot * (Math.PI / 180.0);
			level.sendParticles(ParticleTypes.SNOWFLAKE, this.getX() - Math.sin(a) * 1.4, this.getY() + 0.2,
				this.getZ() + Math.cos(a) * 1.4, 10, 0.4, 0.1, 0.4, 0.04);
		} else if (accion == BRAMAR && pasados == 10) {
			this.playSound(SoundEvents.RAVAGER_ROAR, 0.6F, 0.7F);
		} else if (accion == TOPETAZO && pasados % 26 == 20) {
			this.playSound(SoundEvents.GOAT_RAM_IMPACT, 0.9F, 0.7F);
		}
	}

	@Override
	protected void objetivosPropios() {
		this.goalSelector.addGoal(6, new AccionQuietaGoal(this, ESP_PASTAR, 40, 400,
			m -> m.level().getBlockState(m.blockPosition().below()).is(Blocks.GRASS_BLOCK), m -> {
				if (m.level() instanceof ServerLevel sl && m.tickCount % 8 == 0) {
					BlockPos b = m.blockPosition().below();
					sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, sl.getBlockState(b)), m.getX(), m.getY() + 0.1, m.getZ(), 4, 0.4, 0.05, 0.4, 0.05);
					m.playSound(SoundEvents.GRASS_BREAK, 0.4F, 0.8F);
					if (m.getRandom().nextInt(4) == 0 && sl.getBlockState(b).is(Blocks.GRASS_BLOCK)) {
						sl.setBlock(b, Blocks.DIRT.defaultBlockState(), 2);
					}
				}
			}));
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.playSound(SoundEvents.RAVAGER_ROAR, 0.7F, 1.4F);
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.WHEAT);
	}
}
