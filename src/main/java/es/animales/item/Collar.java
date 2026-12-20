package es.animales.item;

import es.animales.entity.AnimalBase;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Collar con nombre: pónselo a un animal tuyo domesticado. Lleva el nombre del collar (ponle nombre en el yunque)
 * siempre visible, no desaparece nunca y tus golpes no le hacen daño.
 */
public class Collar extends Item {
	public Collar(final Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult interactLivingEntity(final ItemStack stack, final Player player, final LivingEntity objetivo, final InteractionHand hand) {
		if (!(objetivo instanceof AnimalBase a) || !a.isTame() || !a.isOwnedBy(player)) {
			return InteractionResult.PASS;
		}
		if (!player.level().isClientSide()) {
			Component nombre = stack.get(DataComponents.CUSTOM_NAME);
			a.setCustomName(nombre != null ? nombre : a.getName());
			a.setCustomNameVisible(true);
			a.setPersistenceRequired();
			a.ponerCollar();
			a.playSound(es.animales.port.S.v(SoundEvents.ARMOR_EQUIP_LEATHER), 1.0F, 1.3F);
			stack.consume(1, player);
		}
		return InteractionResult.SUCCESS;
	}
}
