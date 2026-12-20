package es.animales.item;

import es.animales.entity.AnimalBase;
import es.animales.entity.Pez;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.Filterable;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

/**
 * Cuaderno de naturalista: úsalo cerca de animales del mod para apuntarlos (hasta 24 bloques). Se abre como un
 * libro con una página por cada animal visto: dónde vive, qué come, cómo es y qué suelta.
 */
public class Cuaderno extends Item {
	public Cuaderno(final Properties properties) {
		super(properties);
	}

	public static Set<String> vistos(final ItemStack s) {
		Set<String> r = new LinkedHashSet<>();
		CompoundTag t = s.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
		t.getList("vistos").ifPresent(l -> l.forEach(e -> e.asString().ifPresent(r::add)));
		return r;
	}

	@Override
	public net.minecraft.world.InteractionResultHolder<ItemStack> use(final Level level, final Player player, final InteractionHand hand) {
		ItemStack s = player.getItemInHand(hand);
		if (level.isClientSide()) {
			return net.minecraft.world.InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
		}
		Set<String> vistos = vistos(s);
		int antes = vistos.size();
		for (Entity e : level.getEntities(player, new AABB(player.blockPosition()).inflate(24),
				e -> e instanceof net.minecraft.world.entity.Mob && BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getNamespace().equals("animales")
				&& CuadernoDatos.ORDEN.contains(BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getPath()))) {
			vistos.add(BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getPath());
		}
		CompoundTag t = s.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
		ListTag l = new ListTag();
		vistos.forEach(v -> l.add(StringTag.valueOf(v)));
		t.put("vistos", l);
		s.set(DataComponents.CUSTOM_DATA, CustomData.of(t));
		int nuevos = vistos.size() - antes;
		if (nuevos > 0) {
			level.playSound(null, player.blockPosition(), SoundEvents.BOOK_PAGE_TURN, SoundSource.PLAYERS, 1.0F, 1.0F);
			player.displayClientMessage(Component.translatable("animales.cuaderno.nuevos", nuevos), true);
		}
		s.set(DataComponents.WRITTEN_BOOK_CONTENT, new WrittenBookContent(Filterable.passThrough("Cuaderno de naturalista"),
			player.getName().getString(), 0, paginas(vistos), true));
		if (player instanceof ServerPlayer sp) {
			sp.openItemGui(s, hand);
		}
		return net.minecraft.world.InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
	}

	private static final String[] CAMPOS = { "vive", "come", "caracter", "suelta" };

	private static List<Filterable<Component>> paginas(final Set<String> vistos) {
		List<Filterable<Component>> p = new ArrayList<>();
		MutableComponent portada = Component.translatable("animales.cuaderno.titulo").withStyle(ChatFormatting.BOLD, ChatFormatting.DARK_GREEN)
			.append(Component.literal("\n\n"))
			.append(Component.translatable("animales.cuaderno.contador", vistos.size(), CuadernoDatos.TOTAL))
			.append(Component.literal("\n\n"))
			.append(Component.translatable("animales.cuaderno.ayuda").withStyle(ChatFormatting.GRAY));
		p.add(Filterable.passThrough(portada));
		for (String id : CuadernoDatos.ORDEN) {
			if (!vistos.contains(id)) {
				continue;
			}
			String base = "animales.cuaderno." + id + ".";
			MutableComponent pg = Component.translatable("entity.animales." + id).withStyle(ChatFormatting.BOLD, ChatFormatting.DARK_BLUE)
				.append(Component.literal("\n\n"));
			for (String campo : CAMPOS) {
				pg.append(Component.translatable("animales.cuaderno." + campo).withStyle(ChatFormatting.DARK_GRAY))
					.append(Component.translatable(base + campo)).append(Component.literal("\n"));
			}
			pg.append(Component.literal("\n")).append(Component.translatable(base + "texto").withStyle(ChatFormatting.ITALIC));
			p.add(Filterable.passThrough(pg));
		}
		return p;
	}
}
