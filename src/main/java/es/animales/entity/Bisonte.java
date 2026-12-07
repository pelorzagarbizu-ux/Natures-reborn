package es.animales.entity;

import es.animales.entity.ai.AccionQuietaGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.level.block.Blocks;

/** Bisonte: neutral, en manada. Pasta (y deja la hierba comida). Si atacas a uno, la manada embiste con la cabeza baja. */
public class Bisonte extends AnimalBase {
	public static final int ESP_PASTAR = 0;
	private static final Sonidos SONIDOS = new Sonidos(SoundEvents.RAVAGER_AMBIENT, SoundEvents.RAVAGER_HURT, SoundEvents.RAVAGER_DEATH,
		SoundEvents.RAVAGER_STEP, 1.35F, 0.15F);

	public Bisonte(final EntityType<? extends Bisonte> type, final Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createAttributes() {
		return createAnimalAttributes().add(Attributes.MAX_HEALTH, 34.0).add(Attributes.MOVEMENT_SPEED, 0.22)
			.add(Attributes.ATTACK_DAMAGE, 6.0).add(Attributes.ATTACK_KNOCKBACK, 2.2).add(Attributes.KNOCKBACK_RESISTANCE, 0.6);
	}

	@Override public Caracter caracter() { return Caracter.NEUTRAL; }
	@Override public Sonidos sonidos() { return SONIDOS; }
	@Override protected boolean defiendeEnGrupo() { return true; }
	@Override protected double velocidadAtaque() { return 1.55; }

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
