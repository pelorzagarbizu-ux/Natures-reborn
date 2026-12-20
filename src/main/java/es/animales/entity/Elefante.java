package es.animales.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Elefante: enorme y tranquilo, pero si lo molestas barrita, embiste y te lanza por los aires.
 * Cerca del agua se ducha con la trompa; las manadas se defienden juntas.
 */
public class Elefante extends AnimalBase {
	public static final int ESP_BARRITO = 1;
	// acciones propias
	public static final int DUCHA = 1, COMER = 2, POLVO = 3, ABANICAR = 4;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.CAMEL_AMBIENT, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH,
		SoundEvents.RAVAGER_STEP, 0.55F, 0.35F);

	public Elefante(final EntityType<? extends Elefante> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 80.0).add(Attributes.MOVEMENT_SPEED, 0.2)
			.add(Attributes.ATTACK_DAMAGE, 10.0).add(Attributes.KNOCKBACK_RESISTANCE, 0.9).add(Attributes.ATTACK_KNOCKBACK, 2.5)
			.add(Attributes.STEP_HEIGHT, 1.1);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.5; }

	/** 0 de sabana (gris), 1 rebozado en polvo rojo, 2 de bosque (oscuro). */
	@Override public int variantes() { return 3; }

	@Override protected boolean tieneAcciones() { return true; }

	@Override
	protected void buscarAccion(final ServerLevel level) {
		int dado = this.random.nextInt(100);
		BlockState suelo = level.getBlockState(this.blockPosition().below());
		boolean hierba = suelo.is(Blocks.GRASS_BLOCK);
		boolean polvo = suelo.is(Blocks.DIRT) || suelo.is(Blocks.COARSE_DIRT) || suelo.is(BlockTags.SAND) || hierba;
		if (this.aguaCerca() != null && dado < 50) {
			this.empezarAccion(DUCHA, 150);
		} else if (hierba && dado < 40) {
			this.empezarAccion(COMER, 180);
		} else if (polvo && !this.isBaby() && dado < 65) {
			this.empezarAccion(POLVO, 150);
		} else if (dado < 85) {
			this.empezarAccion(ABANICAR, 140);
		}
	}

	private BlockPos aguaCerca() {
		BlockPos base = this.blockPosition();
		for (BlockPos p : BlockPos.betweenClosed(base.offset(-3, -1, -3), base.offset(3, 0, 3))) {
			if (this.level().getFluidState(p).isSource()) {
				return p.immutable();
			}
		}
		return null;
	}

	@Override
	protected void durante(final ServerLevel level, final int accion, final int pasados) {
		double a = this.yBodyRot * (Math.PI / 180.0);
		// sobre la cabeza y el lomo
		double x = this.getX() + Math.sin(a) * 0.3, z = this.getZ() - Math.cos(a) * 0.3;
		double y = this.getY() + this.getBbHeight() + 0.4;
		boolean lanzando = pasados % 50 >= 28 && pasados % 50 < 44;
		if (accion == DUCHA && lanzando && pasados % 2 == 0) {
			level.sendParticles(ParticleTypes.SPLASH, x, y, z, 14, 0.6, 0.2, 0.8, 0.3);
			level.sendParticles(ParticleTypes.FALLING_WATER, x, y, z, 8, 0.8, 0.1, 1.0, 0.0);
		} else if (accion == POLVO && lanzando && pasados % 2 == 0) {
			BlockState b = level.getBlockState(this.blockPosition().below());
			if (!b.isAir()) {
				level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, b), x, y, z, 14, 0.7, 0.2, 0.9, 0.05);
				level.sendParticles(ParticleTypes.POOF, x, y - 0.2, z, 2, 0.6, 0.2, 0.8, 0.01);
			}
		}
		if (accion == DUCHA && pasados % 50 == 28) {
			this.playSound(SoundEvents.GENERIC_SPLASH, 1.2F, 0.6F);
		} else if (accion == POLVO && pasados % 50 == 28) {
			this.playSound(SoundEvents.SAND_BREAK, 1.6F, 0.6F);
		} else if (accion == COMER && pasados % 60 == 28) {
			this.playSound(SoundEvents.GRASS_BREAK, 1.4F, 0.7F);
		} else if (accion == COMER && pasados % 60 == 50) {
			this.playSound(SoundEvents.CAMEL_EAT, 1.2F, 0.6F);
		} else if (accion == ABANICAR && pasados % 18 == 9) {
			this.playSound(es.animales.port.S.v(SoundEvents.ARMOR_EQUIP_LEATHER), 0.7F, 0.5F);
		}
	}

	@Override
	protected void alVerObjetivo(final LivingEntity objetivo) {
		this.animacionEspecial(ESP_BARRITO);
		this.playSound(SoundEvents.RAVAGER_ROAR, 2.0F, 1.5F);
	}

	@Override
	protected void alGolpear(final ServerLevel level, final LivingEntity objetivo) {
		objetivo.push(0, 0.6, 0);   // lo lanza por los aires
	}

	@Override
	public boolean isFood(final ItemStack s) {
		return s.is(Items.HAY_BLOCK) || s.is(Items.MELON_SLICE);
	}
}
