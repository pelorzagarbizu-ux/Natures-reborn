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
	public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
		ItemStack caña = player.getItemInHand(hand);
		if (player.fishing != null) {
			return super.use(level, player, hand);
		}
		level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FISHING_BOBBER_THROW, SoundSource.NEUTRAL, 0.5F,
			0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
		if (level instanceof ServerLevel sl) {
			int atraccion = (int) (EnchantmentHelper.getFishingTimeReduction(sl, caña, player) * 20.0F) + 200;
			int suerte = EnchantmentHelper.getFishingLuckBonus(sl, caña, player) + 1;
			Projectile.spawnProjectile(new FishingHook(player, level, suerte, atraccion), sl, caña);
		}
		player.awardStat(Stats.ITEM_USED.get(this));
		caña.causeUseVibration(player, GameEvent.ITEM_INTERACT_START);
		return InteractionResult.SUCCESS;
	}
}
