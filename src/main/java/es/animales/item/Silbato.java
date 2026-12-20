package es.animales.item;

import es.animales.entity.AnimalBase;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

/**
 * Silbato: llama a todos tus animales domesticados (hasta 64 bloques) y vienen a tu lado.
 * Agachado: todos se sientan o se levantan a la vez.
 */
public class Silbato extends Item {
	public Silbato(final Properties properties) {
		super(properties);
	}

	@Override
	public net.minecraft.world.InteractionResultHolder<ItemStack> use(final Level level, final Player player, final InteractionHand hand) {
		level.playSound(null, player.blockPosition(), es.animales.port.S.v(SoundEvents.NOTE_BLOCK_FLUTE), SoundSource.PLAYERS, 1.5F, 1.8F);
		if (level instanceof ServerLevel) {
			int n = 0;
			boolean agachado = player.isShiftKeyDown();
			boolean sentar = false;
			var mios = level.getEntitiesOfClass(AnimalBase.class, new AABB(player.blockPosition()).inflate(64),
				a -> a.isTame() && a.isOwnedBy(player) && !a.subidoAlDueno());
			if (agachado) {
				sentar = mios.stream().noneMatch(AnimalBase::isOrderedToSit);
			}
			for (AnimalBase a : mios) {
				if (agachado) {
					a.setOrderedToSit(sentar);
					a.setInSittingPose(sentar);
				} else {
					a.setOrderedToSit(false);
					a.setInSittingPose(false);
					if (a.distanceTo(player) > 6) {
						a.teleportTo(player.getX() + (a.getRandom().nextDouble() - 0.5) * 2, player.getY(), player.getZ() + (a.getRandom().nextDouble() - 0.5) * 2);
					}
					a.getNavigation().moveTo(player, 1.2);
				}
				n++;
			}
			player.displayClientMessage(Component.translatable(agachado ? (sentar ? "animales.silbato.sentados" : "animales.silbato.levantados")
				: "animales.silbato.llamados", n), true);
			player.getCooldowns().addCooldown(player.getItemInHand(hand), 40);
		}
		return net.minecraft.world.InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
	}
}
