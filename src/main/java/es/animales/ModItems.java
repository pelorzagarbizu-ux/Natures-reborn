package es.animales;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
	private static final List<Item> HUEVOS = new ArrayList<>();
	private static final List<Item> MATERIALES = new ArrayList<>();
	private static final List<Item> COMIDA = new ArrayList<>();

	// ---- lo que sueltan los animales (su uso se decidirá más adelante) ----
	public static final Item PUAS_ERIZO = material("puas_erizo");
	public static final Item COLMILLO_JABALI = material("colmillo_jabali");
	public static final Item PIEL_TIGRE = material("piel_tigre");
	public static final Item PLUMA_FLAMENCO = material("pluma_flamenco");
	public static final Item TROZO_CAPARAZON = material("trozo_caparazon");
	public static final Item ASTA_ALCE = material("asta_alce");
	public static final Item PLUMA_AGUILA = material("pluma_aguila");
	public static final Item PIEL_OSO = material("piel_oso");
	public static final Item PIEL_LEOPARDO = material("piel_leopardo");
	public static final Item PIEL_SERPIENTE = material("piel_serpiente");
	public static final Item PIEL_LOBO = material("piel_lobo");
	public static final Item ESCAMA_KOMODO = material("escama_komodo");
	public static final Item BELLOTA = comida("bellota", 2, 0.2F);
	public static final Item CARNE_JABALI = comida("carne_jabali", 3, 0.3F);
	public static final Item CARNE_BISONTE = comida("carne_bisonte", 4, 0.35F);
	public static final Item CARNE_ALCE = comida("carne_alce", 4, 0.35F);
	public static final Item TENTACULO_CALAMAR = comida("tentaculo_calamar", 3, 0.3F);

	// ---- huevos ----
	public static final Item ERIZO_SPAWN_EGG = huevo("erizo", ModEntities.ERIZO);
	public static final Item JABALI_SPAWN_EGG = huevo("jabali", ModEntities.JABALI);
	public static final Item TIGRE_SPAWN_EGG = huevo("tigre", ModEntities.TIGRE);
	public static final Item NUTRIA_SPAWN_EGG = huevo("nutria", ModEntities.NUTRIA);
	public static final Item FLAMENCO_SPAWN_EGG = huevo("flamenco", ModEntities.FLAMENCO);
	public static final Item KOALA_SPAWN_EGG = huevo("koala", ModEntities.KOALA);
	public static final Item CANGURO_SPAWN_EGG = huevo("canguro", ModEntities.CANGURO);
	public static final Item JIRAFA_SPAWN_EGG = huevo("jirafa", ModEntities.JIRAFA);
	public static final Item ARDILLA_SPAWN_EGG = huevo("ardilla", ModEntities.ARDILLA);
	public static final Item FOCA_SPAWN_EGG = huevo("foca", ModEntities.FOCA);
	public static final Item TORTUGA_GIGANTE_SPAWN_EGG = huevo("tortuga_gigante", ModEntities.TORTUGA_GIGANTE);
	public static final Item BISONTE_SPAWN_EGG = huevo("bisonte", ModEntities.BISONTE);
	public static final Item HIPOPOTAMO_SPAWN_EGG = huevo("hipopotamo", ModEntities.HIPOPOTAMO);
	public static final Item TEJON_SPAWN_EGG = huevo("tejon", ModEntities.TEJON);
	public static final Item ALCE_SPAWN_EGG = huevo("alce", ModEntities.ALCE);
	public static final Item AGUILA_SPAWN_EGG = huevo("aguila", ModEntities.AGUILA);
	public static final Item MOFETA_SPAWN_EGG = huevo("mofeta", ModEntities.MOFETA);
	public static final Item OSO_PARDO_SPAWN_EGG = huevo("oso_pardo", ModEntities.OSO_PARDO);
	public static final Item LEOPARDO_NIEVES_SPAWN_EGG = huevo("leopardo_nieves", ModEntities.LEOPARDO_NIEVES);
	public static final Item SERPIENTE_SPAWN_EGG = huevo("serpiente", ModEntities.SERPIENTE);
	public static final Item LOBO_ARTICO_SPAWN_EGG = huevo("lobo_artico", ModEntities.LOBO_ARTICO);
	public static final Item CALAMAR_GIGANTE_SPAWN_EGG = huevo("calamar_gigante", ModEntities.CALAMAR_GIGANTE);
	public static final Item KOMODO_SPAWN_EGG = huevo("komodo", ModEntities.KOMODO);

	private ModItems() {}

	private static Item registrar(final String name, final UnaryOperator<Item.Properties> props, final boolean esHuevo) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, AnimalesMod.id(name));
		Item.Properties p = props.apply(new Item.Properties()).setId(key);
		return Registry.register(BuiltInRegistries.ITEM, key, esHuevo ? new SpawnEggItem(p) : new Item(p));
	}

	private static Item material(final String name) {
		Item i = registrar(name, p -> p, false);
		MATERIALES.add(i);
		return i;
	}

	private static Item comida(final String name, final int nutricion, final float saturacion) {
		Item i = registrar(name, p -> p.food(new FoodProperties.Builder().nutrition(nutricion).saturationModifier(saturacion).build()), false);
		COMIDA.add(i);
		return i;
	}

	static Item huevo(final String animal, final EntityType<?> type) {
		Item i = registrar(animal + "_spawn_egg", p -> p.spawnEgg(type), true);
		HUEVOS.add(i);
		return i;
	}

	public static void init() {
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(tab -> HUEVOS.forEach(tab::accept));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(tab -> MATERIALES.forEach(tab::accept));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(tab -> COMIDA.forEach(tab::accept));
	}
}
