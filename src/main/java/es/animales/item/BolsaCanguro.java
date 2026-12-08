package es.animales.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;

/** Bolsa de canguro: un inventario portátil de 9 huecos que se guarda dentro del propio objeto. */
public class BolsaCanguro extends Item {
	public BolsaCanguro(final Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
		ItemStack bolsa = player.getItemInHand(hand);
		if (player instanceof ServerPlayer sp) {
			sp.openMenu(new SimpleMenuProvider((id, inv, p) -> new ChestMenu(MenuType.GENERIC_9x1, id, inv, new Contenido(bolsa, p), 1),
				bolsa.getHoverName()));
			level.playSound(null, player.blockPosition(), SoundEvents.ARMOR_EQUIP_LEATHER.value(), net.minecraft.sounds.SoundSource.PLAYERS, 0.8F, 1.2F);
		}
		return InteractionResult.SUCCESS;
	}

	/** Lo que hay dentro: se lee de la bolsa al abrir y se escribe en ella con cada cambio. */
	static class Contenido extends SimpleContainer {
		private final ItemStack bolsa;
		private final Player dueno;

		Contenido(final ItemStack bolsa, final Player dueno) {
			super(9);
			this.bolsa = bolsa;
			this.dueno = dueno;
			bolsa.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY).copyInto(this.getItems());
		}

		@Override
		public void setChanged() {
			super.setChanged();
			// una bolsa no puede ir dentro de otra
			for (int i = 0; i < this.getContainerSize(); i++) {
				ItemStack s = this.getItem(i);
				if (s.getItem() instanceof BolsaCanguro) {
					this.setItem(i, ItemStack.EMPTY);
					if (!this.dueno.getInventory().add(s)) {
						if (this.dueno.level() instanceof net.minecraft.server.level.ServerLevel sl) {
							this.dueno.spawnAtLocation(sl, s);
						}
					}
				}
			}
			this.bolsa.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(this.getItems()));
		}

		@Override
		public boolean stillValid(final Player player) {
			return player == this.dueno && (player.getMainHandItem() == this.bolsa || player.getOffhandItem() == this.bolsa);
		}
	}
}
