package es.animales.port;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Guarda todo lo que el mod crea y lo registra cuando NeoForge lo pide (los objetos ya existen antes, como en la versión Fabric). */
public final class Registro {
	public static final Map<ResourceLocation, Block> BLOQUES = new LinkedHashMap<>();
	public static final Map<ResourceLocation, Item> OBJETOS = new LinkedHashMap<>();
	public static final Map<ResourceLocation, EntityType<?>> ENTIDADES = new LinkedHashMap<>();
	public static final Map<ResourceLocation, CreativeModeTab> PESTANAS = new LinkedHashMap<>();
	public static final List<Consumer<EntityAttributeCreationEvent>> ATRIBUTOS = new ArrayList<>();
	public static final List<Consumer<RegisterSpawnPlacementsEvent>> COLOCACIONES = new ArrayList<>();

	private Registro() {}

	public static <T extends Block> T bloque(final ResourceLocation id, final T b) {
		BLOQUES.put(id, b);
		return b;
	}

	public static <T extends Item> T objeto(final ResourceLocation id, final T i) {
		OBJETOS.put(id, i);
		return i;
	}

	public static <T extends EntityType<?>> T entidad(final ResourceLocation id, final T t) {
		ENTIDADES.put(id, t);
		return t;
	}

	public static void alRegistrar(final RegisterEvent ev) {
		ev.register(Registries.BLOCK, h -> BLOQUES.forEach(h::register));
		ev.register(Registries.ENTITY_TYPE, h -> ENTIDADES.forEach(h::register));
		ev.register(Registries.ITEM, h -> OBJETOS.forEach(h::register));
		ev.register(Registries.CREATIVE_MODE_TAB, h -> PESTANAS.forEach(h::register));
	}
}
