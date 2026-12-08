package es.animales.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Comedero: echa comida dentro (cualquier cosa que se coma, hasta 4 raciones). Tus animales domesticados que estén
 * cerca y heridos vienen a comer y se curan. Así no tienes que ir dándoles de comer uno a uno.
 */
public class Comedero extends Block {
	public static final IntegerProperty COMIDA = IntegerProperty.create("comida", 0, 4);
	private static final VoxelShape FORMA = Block.box(0, 0, 3, 16, 7, 13);

	public Comedero(final BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(COMIDA, 0));
	}

	@Override
	protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(COMIDA);
	}

	@Override
	protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
		return FORMA;
	}

	@Override
	protected InteractionResult useItemOn(final ItemStack stack, final BlockState state, final Level level, final BlockPos pos,
			final Player player, final InteractionHand hand, final BlockHitResult hit) {
		if (stack.has(DataComponents.FOOD) && state.getValue(COMIDA) < 4) {
			if (!level.isClientSide()) {
				stack.consume(1, player);
				level.setBlock(pos, state.setValue(COMIDA, state.getValue(COMIDA) + 1), 3);
				level.playSound(null, pos, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
			}
			return InteractionResult.SUCCESS;
		}
		return InteractionResult.TRY_WITH_EMPTY_HAND;
	}

	/** Lo llama cada animal domesticado de vez en cuando: si hay un comedero con comida cerca y está herido, come. */
	public static boolean comerCerca(final net.minecraft.world.entity.TamableAnimal a, final ServerLevel level) {
		BlockPos centro = a.blockPosition();
		es.animales.AnimalesMod.LOGGER.info("COMEDERO-DEBUG {} en {} tame={} vida={}", a.getType(), centro, a.isTame(), a.getHealth());
		for (BlockPos p : BlockPos.betweenClosed(centro.offset(-6, -2, -6), centro.offset(6, 2, 6))) {
			BlockState s = level.getBlockState(p);
			if (s.getBlock() instanceof Comedero) {
				es.animales.AnimalesMod.LOGGER.info("COMEDERO-DEBUG encontrado {} comida={}", p, s.getValue(COMIDA));
			}
			if (s.getBlock() instanceof Comedero && s.getValue(COMIDA) > 0) {
				if (a.distanceToSqr(p.getX() + 0.5, p.getY(), p.getZ() + 0.5) > 4.0) {
					a.getNavigation().moveTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, 1.1);
					return true;
				}
				level.setBlock(p, s.setValue(COMIDA, s.getValue(COMIDA) - 1), 3);
				a.heal(6.0F);
				level.sendParticles(ParticleTypes.HAPPY_VILLAGER, a.getX(), a.getY() + a.getBbHeight(), a.getZ(), 5, 0.3, 0.3, 0.3, 0.0);
				level.playSound(null, p, SoundEvents.FOX_EAT, SoundSource.NEUTRAL, 0.8F, 1.0F);
				return true;
			}
		}
		return false;
	}
}
