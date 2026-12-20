package es.animales.block;

import net.minecraft.world.ItemInteractionResult;

import es.animales.ModItems;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

/**
 * Nasa: trampa de mimbre para pescar sola. Déjala dentro del agua y poco a poco se va llenando de peces (hasta 4).
 * Con un gusano o un grillo de cebo se llena el doble de rápido. Haz clic para vaciarla.
 */
public class Nasa extends Block implements SimpleWaterloggedBlock {
	public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
	public static final IntegerProperty PECES = IntegerProperty.create("peces", 0, 4);
	public static final BooleanProperty CEBO = BooleanProperty.create("cebo");
	private static final VoxelShape FORMA = Block.box(2, 0, 2, 14, 10, 14);

	public Nasa(final BlockBehaviour.Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(WATERLOGGED, false).setValue(PECES, 0).setValue(CEBO, false));
	}

	@Override
	protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(WATERLOGGED, PECES, CEBO);
	}

	@Override
	public @Nullable BlockState getStateForPlacement(final BlockPlaceContext context) {
		return this.defaultBlockState().setValue(WATERLOGGED, context.getLevel().getFluidState(context.getClickedPos()).is(Fluids.WATER));
	}

	@Override
	protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
		return FORMA;
	}

	@Override
	protected boolean isRandomlyTicking(final BlockState state) {
		return state.getValue(WATERLOGGED) && state.getValue(PECES) < 4;
	}

	@Override
	protected void randomTick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {
		if (random.nextInt(state.getValue(CEBO) ? 4 : 8) == 0) {
			level.setBlock(pos, state.setValue(PECES, state.getValue(PECES) + 1), 3);
		}
	}

	/** Lo que se puede encontrar en la nasa: peces del mod y alguno vanilla. */
	public static Item pezAlAzar(final RandomSource r) {
		List<Item> l = new ArrayList<>(ModItems.PESCADOS.values());
		l.add(Items.COD);
		l.add(Items.SALMON);
		return l.get(r.nextInt(l.size()));
	}

	@Override
	protected ItemInteractionResult useItemOn(final ItemStack stack, final BlockState state, final Level level, final BlockPos pos,
			final Player player, final InteractionHand hand, final BlockHitResult hit) {
		if (!state.getValue(CEBO) && (stack.is(ModItems.GUSANO) || stack.is(ModItems.GRILLO))) {
			if (!level.isClientSide()) {
				stack.consume(1, player);
				level.setBlock(pos, state.setValue(CEBO, true), 3);
				level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM, SoundSource.BLOCKS, 0.8F, 1.0F);
			}
			return ItemInteractionResult.SUCCESS;
		}
		return ItemItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION_TO_DEFAULT_BLOCK_INTERACTION;
	}

	@Override
	protected InteractionResult useWithoutItem(final BlockState state, final Level level, final BlockPos pos, final Player player, final BlockHitResult hit) {
		int n = state.getValue(PECES);
		if (n == 0) {
			return InteractionResult.PASS;
		}
		if (level instanceof ServerLevel sl) {
			for (int i = 0; i < n; i++) {
				Block.popResource(sl, pos.above(), new ItemStack(pezAlAzar(sl.getRandom())));
			}
			sl.setBlock(pos, state.setValue(PECES, 0).setValue(CEBO, false), 3);
			sl.playSound(null, pos, SoundEvents.FISHING_BOBBER_SPLASH, SoundSource.BLOCKS, 1.0F, 1.0F);
		}
		return InteractionResult.SUCCESS;
	}

	@Override
	protected BlockState updateShape(final BlockState state, final Direction dir, final BlockState neighbourState, final LevelAccessor level, final BlockPos pos, final BlockPos neighbourPos) {
		if (state.getValue(WATERLOGGED)) {
			level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		}
		return super.updateShape(state, dir, neighbourState, level, pos, neighbourPos);
	}

	@Override
	protected FluidState getFluidState(final BlockState state) {
		return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
	}
}
