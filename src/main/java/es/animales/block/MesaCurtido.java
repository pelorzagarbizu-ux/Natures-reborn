package es.animales.block;

import net.minecraft.world.ItemInteractionResult;

import es.animales.ModItems;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/**
 * Mesa de curtido: usa una piel cruda sobre ella y obtienes la piel curtida de su tipo (polar, sabana, escamas o
 * gruesa). Agachado curte todo el montón de golpe. Sin la mesa no se pueden hacer las armaduras de piel.
 */
public class MesaCurtido extends Block {
	public MesaCurtido(final BlockBehaviour.Properties properties) {
		super(properties);
	}

	/** Piel cruda → piel curtida. */
	public static Map<Item, Item> recetas() {
		return Map.ofEntries(
			Map.entry(ModItems.PIEL_LOBO, ModItems.PIEL_CURTIDA_POLAR), Map.entry(ModItems.PIEL_LEOPARDO, ModItems.PIEL_CURTIDA_POLAR),
			Map.entry(ModItems.PIEL_MORSA, ModItems.PIEL_CURTIDA_POLAR),
			Map.entry(ModItems.PIEL_LEON, ModItems.PIEL_CURTIDA_SABANA), Map.entry(ModItems.PIEL_GUEPARDO, ModItems.PIEL_CURTIDA_SABANA),
			Map.entry(ModItems.PIEL_TIGRE, ModItems.PIEL_CURTIDA_SABANA), Map.entry(ModItems.PIEL_CEBRA, ModItems.PIEL_CURTIDA_SABANA),
			Map.entry(ModItems.ESCAMA_COCODRILO, ModItems.ESCAMAS_CURTIDAS), Map.entry(ModItems.ESCAMA_KOMODO, ModItems.ESCAMAS_CURTIDAS),
			Map.entry(ModItems.PIEL_SERPIENTE, ModItems.ESCAMAS_CURTIDAS),
			Map.entry(ModItems.PIEL_ELEFANTE, ModItems.PIEL_CURTIDA_GRUESA), Map.entry(ModItems.PIEL_RINOCERONTE, ModItems.PIEL_CURTIDA_GRUESA),
			Map.entry(ModItems.PIEL_OSO, ModItems.PIEL_CURTIDA_GRUESA),
			Map.entry(ModItems.PIEL_OSO_POLAR, ModItems.PIEL_CURTIDA_POLAR),
			Map.entry(ModItems.PIEL_LINCE, ModItems.PIEL_CURTIDA_SABANA), Map.entry(ModItems.PIEL_HIENA, ModItems.PIEL_CURTIDA_SABANA),
			Map.entry(ModItems.PIEL_JAGUAR, ModItems.PIEL_CURTIDA_SABANA),
			Map.entry(ModItems.PIEL_PUMA, ModItems.PIEL_CURTIDA_SABANA),
			Map.entry(ModItems.LANA_YAK, ModItems.PIEL_CURTIDA_POLAR));
	}

	@Override
	protected ItemInteractionResult useItemOn(final ItemStack stack, final BlockState state, final Level level, final BlockPos pos,
			final Player player, final InteractionHand hand, final BlockHitResult hit) {
		Item resultado = recetas().get(stack.getItem());
		if (resultado == null) {
			return stack.isEmpty() ? ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION : ItemItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION_TO_DEFAULT_BLOCK_INTERACTION;
		}
		if (level instanceof ServerLevel sl) {
			int n = player.isShiftKeyDown() ? stack.getCount() : 1;
			ItemStack origen = stack.copyWithCount(1);
			stack.consume(n, player);
			ItemStack curtida = new ItemStack(resultado, n);
			if (!player.getInventory().add(curtida)) {
				player.spawnAtLocation(curtida);
			}
			sl.playSound(null, pos, es.animales.port.S.v(SoundEvents.ARMOR_EQUIP_LEATHER), SoundSource.BLOCKS, 1.0F, 0.8F);
			sl.playSound(null, pos, SoundEvents.BOOK_PAGE_TURN, SoundSource.BLOCKS, 0.8F, 0.6F);
			sl.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, origen), pos.getX() + 0.5, pos.getY() + 1.05, pos.getZ() + 0.5,
				12, 0.25, 0.05, 0.25, 0.05);
		}
		return ItemInteractionResult.SUCCESS;
	}

	@Override
	protected InteractionResult useWithoutItem(final BlockState state, final Level level, final BlockPos pos, final Player player,
			final BlockHitResult hit) {
		if (!level.isClientSide()) {
			player.displayClientMessage(Component.translatable("animales.mesa.uso"), true);
		}
		return InteractionResult.SUCCESS;
	}
}
