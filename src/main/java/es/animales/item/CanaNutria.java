package es.animales.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

/** Caña de nutria: como una caña normal, pero los peces pican antes (como Atracción II) y con algo más de suerte. */
public class CanaNutria extends FishingRodItem {
	public CanaNutria(final Properties properties) {
		super(properties);
	}

	@Override
	public net.minecraft.world.InteractionResultHolder<ItemStack> use(final Level level, final Player player, final InteractionHand hand) {
		ItemStack caña = player.getItemInHand(hand);
		if (player.fishing != null) {
			return super.use(level, player, hand);
		}
		Cebo.lanzar(level, player, hand, 200, 1);
		return net.minecraft.world.InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
	}
}
