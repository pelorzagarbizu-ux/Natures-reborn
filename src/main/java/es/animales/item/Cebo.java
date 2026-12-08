package es.animales.item;

import es.animales.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

/**
 * Cebo: si al lanzar la caña llevas un gusano o un grillo en la otra mano, se gasta uno y los peces pican antes
 * (como un nivel más de Atracción) y con algo más de suerte.
 */
public final class Cebo {
	private Cebo() {}

	/** Gasta un cebo de la otra mano si lo hay. Devuelve true si se ha usado. */
	public static boolean gastar(final Player player, final InteractionHand manoCana) {
		InteractionHand otra = manoCana == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
		ItemStack s = player.getItemInHand(otra);
		if (s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO)) {
			s.consume(1, player);
			return true;
		}
		return false;
	}

	public static boolean tieneCebo(final Player player, final InteractionHand manoCana) {
		InteractionHand otra = manoCana == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
		ItemStack s = player.getItemInHand(otra);
		return s.is(ModItems.GUSANO) || s.is(ModItems.GRILLO);
	}

	/** Lanza la caña como la vanilla, con los extras de atracción y suerte. */
	public static void lanzar(final Level level, final Player player, final InteractionHand hand, final int atraccionExtra, final int suerteExtra) {
		ItemStack cana = player.getItemInHand(hand);
		level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.FISHING_BOBBER_THROW, SoundSource.NEUTRAL, 0.5F,
			0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
		if (level instanceof ServerLevel sl) {
			boolean cebo = gastar(player, hand);
			int atraccion = (int) (EnchantmentHelper.getFishingTimeReduction(sl, cana, player) * 20.0F) + atraccionExtra + (cebo ? 100 : 0);
			int suerte = EnchantmentHelper.getFishingLuckBonus(sl, cana, player) + suerteExtra + (cebo ? 1 : 0);
			Projectile.spawnProjectile(new FishingHook(player, level, suerte, atraccion), sl, cana);
		}
		player.awardStat(Stats.ITEM_USED.get(cana.getItem()));
		cana.causeUseVibration(player, GameEvent.ITEM_INTERACT_START);
	}
}
