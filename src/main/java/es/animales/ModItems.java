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
import es.animales.item.CanaNutria;
import es.animales.item.FlechaAguilaItem;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class ModItems {
	private static final List<Item> HUEVOS = new ArrayList<>();
	private static final List<Item> MATERIALES = new ArrayList<>();
	private static final List<Item> COMIDA = new ArrayList<>();
	private static final List<Item> COMBATE = new ArrayList<>();
	private static final List<Item> HERRAMIENTAS = new ArrayList<>();

	// ---- materiales de armadura y herramientas ----
	private static TagKey<Item> etiqueta(final String n) { return TagKey.create(Registries.ITEM, AnimalesMod.id(n)); }

	private static ResourceKey<EquipmentAsset> aspecto(final String n) { return ResourceKey.create(EquipmentAssets.ROOT_ID, AnimalesMod.id(n)); }

	private static java.util.Map<ArmorType, Integer> defensa(final int botas, final int pantalon, final int peto, final int casco) {
		return java.util.Map.of(ArmorType.BOOTS, botas, ArmorType.LEGGINGS, pantalon, ArmorType.CHESTPLATE, peto, ArmorType.HELMET, casco,
			ArmorType.BODY, peto);
	}

	public static final ArmorMaterial POLAR = new ArmorMaterial(14, defensa(1, 3, 4, 2), 14, SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0.0F,
		etiqueta("repara_polar"), aspecto("polar"));
	public static final ArmorMaterial SABANA = new ArmorMaterial(13, defensa(1, 3, 4, 2), 16, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
		etiqueta("repara_sabana"), aspecto("sabana"));
	public static final ArmorMaterial ESCAMAS = new ArmorMaterial(18, defensa(2, 4, 5, 2), 12, SoundEvents.ARMOR_EQUIP_TURTLE, 1.0F, 0.0F,
		etiqueta("repara_escamas"), aspecto("escamas"));
	public static final ArmorMaterial COLOSO = new ArmorMaterial(26, defensa(3, 6, 7, 3), 9, SoundEvents.ARMOR_EQUIP_IRON, 2.5F, 0.15F,
		etiqueta("repara_coloso"), aspecto("coloso"));
	public static final ArmorMaterial PLUMAS = new ArmorMaterial(9, defensa(1, 1, 1, 1), 15, SoundEvents.ARMOR_EQUIP_LEATHER, 0.0F, 0.0F,
		etiqueta("repara_plumas"), aspecto("plumas"));
	public static final ToolMaterial MAT_CASTOR = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 500, 9.0F, 2.0F, 14, etiqueta("repara_diente"));
	public static final ToolMaterial MAT_TIBURON = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 300, 6.0F, 2.0F, 14, etiqueta("repara_diente"));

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

	// ---- segunda tanda: lo que sueltan ----
	public static final Item DIENTE_CASTOR = material("diente_castor");
	public static final Item BIGOTE_NUTRIA = material("bigote_nutria");
	public static final Item PIEL_LEON = material("piel_leon");
	public static final Item PIEL_CEBRA = material("piel_cebra");
	public static final Item PIEL_GUEPARDO = material("piel_guepardo");
	public static final Item PIEL_ELEFANTE = material("piel_elefante");
	public static final Item PIEL_RINOCERONTE = material("piel_rinoceronte");
	public static final Item PIEL_MORSA = material("piel_morsa");
	public static final Item COLMILLO_MORSA = material("colmillo_morsa");
	public static final Item ESCAMA_COCODRILO = material("escama_cocodrilo");
	public static final Item DIENTE_TIBURON = material("diente_tiburon");
	public static final Item TINTA_PULPO = material("tinta_pulpo");
	public static final Item PLUMA_TUCAN = material("pluma_tucan");
	public static final Item AGUIJON_ESCORPION = material("aguijon_escorpion");
	public static final Item PIEL_CURTIDA_POLAR = material("piel_curtida_polar");
	public static final Item PIEL_CURTIDA_SABANA = material("piel_curtida_sabana");
	public static final Item ESCAMAS_CURTIDAS = material("escamas_curtidas");
	public static final Item PIEL_CURTIDA_GRUESA = material("piel_curtida_gruesa");

	// ---- comida ----
	public static final Item GRILLO = comida("grillo", 1, 0.1F);
	public static final Item GUSANO = comida("gusano", 1, 0.1F);
	public static final Item CARNE_COCODRILO = comida("carne_cocodrilo", 3, 0.3F);
	public static final Item CARNE_COCODRILO_COCINADA = comida("carne_cocodrilo_cocinada", 7, 0.7F);
	public static final Item CARNE_JABALI_COCINADA = comida("carne_jabali_cocinada", 7, 0.75F);
	public static final Item CARNE_BISONTE_COCINADA = comida("carne_bisonte_cocinada", 8, 0.8F);
	public static final Item CARNE_ALCE_COCINADA = comida("carne_alce_cocinada", 8, 0.8F);
	public static final Item TENTACULO_CALAMAR_COCINADO = comida("tentaculo_calamar_cocinado", 6, 0.6F);
	public static final Item PESCADO_AHUMADO = comida("pescado_ahumado", 7, 0.8F);

	// ---- herramientas y armas ----
	public static final Item HACHA_CASTOR = herramienta("hacha_castor", Item::new, p -> p.axe(MAT_CASTOR, 6.0F, -3.0F));
	public static final Item CANA_NUTRIA = herramienta("cana_nutria", CanaNutria::new, p -> p.durability(160).enchantable(1));
	public static final Item DAGA_TIBURON = arma("daga_tiburon", Item::new, p -> p.sword(MAT_TIBURON, 2.0F, -1.6F));
	public static final Item ARPON_MORSA = arma("arpon_morsa", TridentItem::new, p -> p.rarity(Rarity.UNCOMMON).durability(200)
		.attributes(TridentItem.createAttributes()).component(DataComponents.TOOL, TridentItem.createToolProperties()).enchantable(1));
	public static final Item FLECHA_AGUILA = arma("flecha_aguila", FlechaAguilaItem::new, p -> p);
	public static final Item ESCUDO_CAPARAZON = arma("escudo_caparazon", Item::new, p -> p.durability(600).repairable(etiqueta("repara_caparazon"))
		.equippable(EquipmentSlot.OFFHAND).enchantable(1)
		.component(DataComponents.BLOCKS_ATTACKS, new BlocksAttacks(0.25F, 0.8F,
			List.of(new BlocksAttacks.DamageReduction(100.0F, Optional.empty(), 0.0F, 1.0F)),
			new BlocksAttacks.ItemDamageFunction(3.0F, 1.0F, 0.6F), Optional.empty(),
			Optional.of(SoundEvents.SHIELD_BLOCK), Optional.of(SoundEvents.SHIELD_BREAK))));

	// ---- armaduras ----
	public static final Item CASCO_POLAR = armadura("casco_polar", POLAR, ArmorType.HELMET, null, 0);
	public static final Item PETO_POLAR = armadura("peto_polar", POLAR, ArmorType.CHESTPLATE, null, 0);
	public static final Item PANTALON_POLAR = armadura("pantalon_polar", POLAR, ArmorType.LEGGINGS, null, 0);
	public static final Item BOTAS_POLAR = armadura("botas_polar", POLAR, ArmorType.BOOTS, null, 0);
	public static final Item CASCO_SABANA = armadura("casco_sabana", SABANA, ArmorType.HELMET, Attributes.MOVEMENT_SPEED, 0.04);
	public static final Item PETO_SABANA = armadura("peto_sabana", SABANA, ArmorType.CHESTPLATE, Attributes.MOVEMENT_SPEED, 0.04);
	public static final Item PANTALON_SABANA = armadura("pantalon_sabana", SABANA, ArmorType.LEGGINGS, Attributes.MOVEMENT_SPEED, 0.04);
	public static final Item BOTAS_SABANA = armadura("botas_sabana", SABANA, ArmorType.BOOTS, Attributes.MOVEMENT_SPEED, 0.04);
	public static final Item CASCO_ESCAMAS = armadura("casco_escamas", ESCAMAS, ArmorType.HELMET, Attributes.OXYGEN_BONUS, 1.0);
	public static final Item PETO_ESCAMAS = armadura("peto_escamas", ESCAMAS, ArmorType.CHESTPLATE, Attributes.OXYGEN_BONUS, 1.0);
	public static final Item PANTALON_ESCAMAS = armadura("pantalon_escamas", ESCAMAS, ArmorType.LEGGINGS, Attributes.WATER_MOVEMENT_EFFICIENCY, 0.15);
	public static final Item BOTAS_ESCAMAS = armadura("botas_escamas", ESCAMAS, ArmorType.BOOTS, Attributes.WATER_MOVEMENT_EFFICIENCY, 0.15);
	public static final Item CASCO_COLOSO = armadura("casco_coloso", COLOSO, ArmorType.HELMET, Attributes.MOVEMENT_SPEED, -0.03);
	public static final Item PETO_COLOSO = armadura("peto_coloso", COLOSO, ArmorType.CHESTPLATE, Attributes.MOVEMENT_SPEED, -0.03);
	public static final Item PANTALON_COLOSO = armadura("pantalon_coloso", COLOSO, ArmorType.LEGGINGS, Attributes.MOVEMENT_SPEED, -0.03);
	public static final Item BOTAS_COLOSO = armadura("botas_coloso", COLOSO, ArmorType.BOOTS, Attributes.MOVEMENT_SPEED, -0.03);
	public static final Item BOTAS_PLUMAS = armadura("botas_plumas", PLUMAS, ArmorType.BOOTS, null, 0);

	// ---- bloques ----
	public static final Item MESA_CURTIDO = registrarCon("mesa_curtido", p -> new BlockItem(ModBlocks.MESA_CURTIDO, p.useBlockDescriptionPrefix()), p -> p);
	public static final Item FAROL_ESPELEOLOGO = registrarCon("farol_espeleologo", p -> new BlockItem(ModBlocks.FAROL_ESPELEOLOGO, p.useBlockDescriptionPrefix()), p -> p);
	public static final Item PECERA = registrarCon("pecera", p -> new BlockItem(ModBlocks.PECERA, p.useBlockDescriptionPrefix()), p -> p);
	public static final Item NASA = registrarCon("nasa", p -> new BlockItem(ModBlocks.NASA, p.useBlockDescriptionPrefix()), p -> p);
	public static final Item COMEDERO = registrarCon("comedero", p -> new BlockItem(ModBlocks.COMEDERO, p.useBlockDescriptionPrefix()), p -> p);

	// ---- funciones para cuidar animales ----
	public static final Item SILBATO = herramienta("silbato", es.animales.item.Silbato::new, p -> p.stacksTo(1));
	public static final Item COLLAR = herramienta("collar", es.animales.item.Collar::new, p -> p.stacksTo(16));
	public static final Item JAULA = herramienta("jaula", es.animales.item.Jaula::new, p -> p.stacksTo(16));
	public static final Item PRISMATICOS = herramienta("prismaticos", net.minecraft.world.item.SpyglassItem::new, p -> p.stacksTo(1));
	public static final Item GUANTE_CETRERIA = herramienta("guante_cetreria", Item::new, p -> p.stacksTo(1));
	public static final Item CUADERNO = herramienta("cuaderno", es.animales.item.Cuaderno::new, p -> p.stacksTo(1));

	// ---- huevos ----
	public static final Item ERIZO_SPAWN_EGG = huevo("erizo", ModEntities.ERIZO);
	public static final Item JABALI_SPAWN_EGG = huevo("jabali", ModEntities.JABALI);
	public static final Item TIGRE_SPAWN_EGG = huevo("tigre", ModEntities.TIGRE);
	public static final Item NUTRIA_SPAWN_EGG = huevo("nutria", ModEntities.NUTRIA);
	public static final Item FLAMENCO_SPAWN_EGG = huevo("flamenco", ModEntities.FLAMENCO);
	public static final Item KOALA_SPAWN_EGG = huevo("koala", ModEntities.KOALA);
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
	public static final Item CASTOR_SPAWN_EGG = huevo("castor", ModEntities.CASTOR);
	public static final Item LEON_SPAWN_EGG = huevo("leon", ModEntities.LEON);
	public static final Item CEBRA_SPAWN_EGG = huevo("cebra", ModEntities.CEBRA);
	public static final Item ELEFANTE_SPAWN_EGG = huevo("elefante", ModEntities.ELEFANTE);
	public static final Item RINOCERONTE_SPAWN_EGG = huevo("rinoceronte", ModEntities.RINOCERONTE);
	public static final Item GUEPARDO_SPAWN_EGG = huevo("guepardo", ModEntities.GUEPARDO);
	public static final Item SURICATA_SPAWN_EGG = huevo("suricata", ModEntities.SURICATA);
	public static final Item ESCORPION_SPAWN_EGG = huevo("escorpion", ModEntities.ESCORPION);
	public static final Item GORILA_SPAWN_EGG = huevo("gorila", ModEntities.GORILA);
	public static final Item PEREZOSO_SPAWN_EGG = huevo("perezoso", ModEntities.PEREZOSO);
	public static final Item TUCAN_SPAWN_EGG = huevo("tucan", ModEntities.TUCAN);
	public static final Item CAMALEON_SPAWN_EGG = huevo("camaleon", ModEntities.CAMALEON);
	public static final Item COCODRILO_SPAWN_EGG = huevo("cocodrilo", ModEntities.COCODRILO);
	public static final Item CAPIBARA_SPAWN_EGG = huevo("capibara", ModEntities.CAPIBARA);
	public static final Item ORNITORRINCO_SPAWN_EGG = huevo("ornitorrinco", ModEntities.ORNITORRINCO);
	public static final Item TIBURON_SPAWN_EGG = huevo("tiburon", ModEntities.TIBURON);
	public static final Item PULPO_SPAWN_EGG = huevo("pulpo", ModEntities.PULPO);
	public static final Item PINGUINO_SPAWN_EGG = huevo("pinguino", ModEntities.PINGUINO);
	public static final Item MORSA_SPAWN_EGG = huevo("morsa", ModEntities.MORSA);
	public static final Item MAPACHE_SPAWN_EGG = huevo("mapache", ModEntities.MAPACHE);
	public static final Item PINGUINO_MACARONI_SPAWN_EGG = huevo("pinguino_macaroni", ModEntities.PINGUINO_MACARONI);
	public static final Item PANDA_ROJO_SPAWN_EGG = huevo("panda_rojo", ModEntities.PANDA_ROJO);

	// ---- tercera tanda ----
	public static final Item LINCE_SPAWN_EGG = huevo("lince", ModEntities.LINCE);
	public static final Item RENO_SPAWN_EGG = huevo("reno", ModEntities.RENO);
	public static final Item HIENA_SPAWN_EGG = huevo("hiena", ModEntities.HIENA);
	public static final Item PAVO_REAL_SPAWN_EGG = huevo("pavo_real", ModEntities.PAVO_REAL);
	public static final Item BUHO_SPAWN_EGG = huevo("buho", ModEntities.BUHO);
	public static final Item OSO_HORMIGUERO_SPAWN_EGG = huevo("oso_hormiguero", ModEntities.OSO_HORMIGUERO);
	public static final Item OSO_POLAR_SPAWN_EGG = huevo("oso_polar", ModEntities.OSO_POLAR);
	public static final Item JAGUAR_SPAWN_EGG = huevo("jaguar", ModEntities.JAGUAR);
	public static final Item AVESTRUZ_SPAWN_EGG = huevo("avestruz", ModEntities.AVESTRUZ);
	// ---- cuarta tanda ----
	public static final Item LANA_YAK = material("lana_yak");
	public static final Item CARNE_CIERVO = comida("carne_ciervo", 3, 0.3F);
	public static final Item CARNE_CIERVO_COCINADA = comida("carne_ciervo_cocinada", 8, 0.8F);
	public static final Item ASTA_CIERVO = material("asta_ciervo");
	public static final Item PIEL_PUMA = material("piel_puma");
	public static final Item ESCAMA_PANGOLIN = material("escama_pangolin");
	public static final Item PUA_PUERCOESPIN = material("pua_puercoespin");
	public static final Item PLUMA_CONDOR = material("pluma_condor");
	public static final Item PLUMA_CISNE = material("pluma_cisne");
	public static final Item COLMILLO_NARVAL = material("colmillo_narval");
	public static final Item GELATINA_MEDUSA = material("gelatina_medusa");
	public static final Item PINZA_CANGREJO = material("pinza_cangrejo");
	public static final Item CARNE_CANGREJO = comida("carne_cangrejo", 2, 0.2F);
	public static final Item CARNE_CANGREJO_COCINADA = comida("carne_cangrejo_cocinada", 6, 0.7F);
	public static final Item CACA_WOMBAT = material("caca_wombat");
	public static final Item GUANO = material("guano");
	public static final Item SEDA_CUEVA = material("seda_cueva");
	public static final Item QUITINA = material("quitina");
	public static final Item NIDO_SALANGANA = material("nido_salangana");
	public static final Item ORANGUTAN_SPAWN_EGG = huevo("orangutan", ModEntities.ORANGUTAN);
	public static final Item CHIMPANCE_SPAWN_EGG = huevo("chimpance", ModEntities.CHIMPANCE);
	public static final Item LEMUR_SPAWN_EGG = huevo("lemur", ModEntities.LEMUR);
	public static final Item OKAPI_SPAWN_EGG = huevo("okapi", ModEntities.OKAPI);
	public static final Item TAPIR_SPAWN_EGG = huevo("tapir", ModEntities.TAPIR);
	public static final Item NU_SPAWN_EGG = huevo("nu", ModEntities.NU);
	public static final Item BUFALO_SPAWN_EGG = huevo("bufalo", ModEntities.BUFALO);
	public static final Item GACELA_SPAWN_EGG = huevo("gacela", ModEntities.GACELA);
	public static final Item CIERVO_SPAWN_EGG = huevo("ciervo", ModEntities.CIERVO);
	public static final Item CABRA_MONTES_SPAWN_EGG = huevo("cabra_montes", ModEntities.CABRA_MONTES);
	public static final Item YAK_SPAWN_EGG = huevo("yak", ModEntities.YAK);
	public static final Item LOBO_IBERICO_SPAWN_EGG = huevo("lobo_iberico", ModEntities.LOBO_IBERICO);
	public static final Item PUMA_SPAWN_EGG = huevo("puma", ModEntities.PUMA);
	public static final Item CARACAL_SPAWN_EGG = huevo("caracal", ModEntities.CARACAL);
	public static final Item FENEC_SPAWN_EGG = huevo("fenec", ModEntities.FENEC);
	public static final Item PANGOLIN_SPAWN_EGG = huevo("pangolin", ModEntities.PANGOLIN);
	public static final Item PUERCOESPIN_SPAWN_EGG = huevo("puercoespin", ModEntities.PUERCOESPIN);
	public static final Item DEMONIO_TASMANIA_SPAWN_EGG = huevo("demonio_tasmania", ModEntities.DEMONIO_TASMANIA);
	public static final Item WOMBAT_SPAWN_EGG = huevo("wombat", ModEntities.WOMBAT);
	public static final Item EQUIDNA_SPAWN_EGG = huevo("equidna", ModEntities.EQUIDNA);
	public static final Item TEJON_MIEL_SPAWN_EGG = huevo("tejon_miel", ModEntities.TEJON_MIEL);
	public static final Item MARMOTA_SPAWN_EGG = huevo("marmota", ModEntities.MARMOTA);
	public static final Item LIEBRE_ARTICA_SPAWN_EGG = huevo("liebre_artica", ModEntities.LIEBRE_ARTICA);
	public static final Item KIWI_SPAWN_EGG = huevo("kiwi", ModEntities.KIWI);
	public static final Item CASUARIO_SPAWN_EGG = huevo("casuario", ModEntities.CASUARIO);
	public static final Item PELICANO_SPAWN_EGG = huevo("pelicano", ModEntities.PELICANO);
	public static final Item CIGUENA_SPAWN_EGG = huevo("ciguena", ModEntities.CIGUENA);
	public static final Item CONDOR_SPAWN_EGG = huevo("condor", ModEntities.CONDOR);
	public static final Item FRAILECILLO_SPAWN_EGG = huevo("frailecillo", ModEntities.FRAILECILLO);
	public static final Item COLIBRI_SPAWN_EGG = huevo("colibri", ModEntities.COLIBRI);
	public static final Item MARTIN_PESCADOR_SPAWN_EGG = huevo("martin_pescador", ModEntities.MARTIN_PESCADOR);
	public static final Item CISNE_SPAWN_EGG = huevo("cisne", ModEntities.CISNE);
	public static final Item IGUANA_MARINA_SPAWN_EGG = huevo("iguana_marina", ModEntities.IGUANA_MARINA);
	public static final Item ANACONDA_SPAWN_EGG = huevo("anaconda", ModEntities.ANACONDA);
	public static final Item COBRA_SPAWN_EGG = huevo("cobra", ModEntities.COBRA);
	public static final Item ORCA_SPAWN_EGG = huevo("orca", ModEntities.ORCA);
	public static final Item BALLENA_SPAWN_EGG = huevo("ballena", ModEntities.BALLENA);
	public static final Item NARVAL_SPAWN_EGG = huevo("narval", ModEntities.NARVAL);
	public static final Item MEDUSA_SPAWN_EGG = huevo("medusa", ModEntities.MEDUSA);
	public static final Item CANGREJO_SPAWN_EGG = huevo("cangrejo", ModEntities.CANGREJO);
	public static final Item LEON_MARINO_SPAWN_EGG = huevo("leon_marino", ModEntities.LEON_MARINO);
	public static final Item MANATI_SPAWN_EGG = huevo("manati", ModEntities.MANATI);
	public static final Item GIBON_SPAWN_EGG = huevo("gibon", ModEntities.GIBON);
	public static final Item MANDRIL_SPAWN_EGG = huevo("mandril", ModEntities.MANDRIL);
	public static final Item NUMBAT_SPAWN_EGG = huevo("numbat", ModEntities.NUMBAT);
	public static final Item PERRO_SALVAJE_SPAWN_EGG = huevo("perro_salvaje", ModEntities.PERRO_SALVAJE);
	public static final Item LOBO_CRIN_SPAWN_EGG = huevo("lobo_crin", ModEntities.LOBO_CRIN);
	public static final Item SERVAL_SPAWN_EGG = huevo("serval", ModEntities.SERVAL);
	public static final Item COATI_SPAWN_EGG = huevo("coati", ModEntities.COATI);
	public static final Item HURON_SPAWN_EGG = huevo("huron", ModEntities.HURON);
	public static final Item CIEMPIES_GIGANTE_SPAWN_EGG = huevo("ciempies_gigante", ModEntities.CIEMPIES_GIGANTE);
	public static final Item GRILLO_CUEVA_SPAWN_EGG = huevo("grillo_cueva", ModEntities.GRILLO_CUEVA);
	public static final Item ARANA_CIEGA_SPAWN_EGG = huevo("arana_ciega", ModEntities.ARANA_CIEGA);
	public static final Item SAPO_PARTERO_SPAWN_EGG = huevo("sapo_partero", ModEntities.SAPO_PARTERO);
	public static final Item RANA_CUEVA_SPAWN_EGG = huevo("rana_cueva", ModEntities.RANA_CUEVA);
	public static final Item SALANGANA_SPAWN_EGG = huevo("salangana", ModEntities.SALANGANA);
	public static final Item GUACHARO_SPAWN_EGG = huevo("guacharo", ModEntities.GUACHARO);
	public static final Item MURCIELAGO_OREJUDO_SPAWN_EGG = huevo("murcielago_orejudo", ModEntities.MURCIELAGO_OREJUDO);
	public static final Item MURCIELAGO_PESCADOR_SPAWN_EGG = huevo("murcielago_pescador", ModEntities.MURCIELAGO_PESCADOR);
	public static final Item MURCIELAGO_VAMPIRO_SPAWN_EGG = huevo("murcielago_vampiro", ModEntities.MURCIELAGO_VAMPIRO);
	public static final Item MURCIELAGO_HERRADURA_SPAWN_EGG = huevo("murcielago_herradura", ModEntities.MURCIELAGO_HERRADURA);
	public static final Item CECILIA_SPAWN_EGG = huevo("cecilia", ModEntities.CECILIA);
	public static final Item SALAMANDRA_CHINA_SPAWN_EGG = huevo("salamandra_china", ModEntities.SALAMANDRA_CHINA);
	public static final Item SALAMANDRA_CUEVA_SPAWN_EGG = huevo("salamandra_cueva", ModEntities.SALAMANDRA_CUEVA);
	public static final Item OLM_SPAWN_EGG = huevo("olm", ModEntities.OLM);
	public static final Item CULEBRA_CUEVAS_SPAWN_EGG = huevo("culebra_cuevas", ModEntities.CULEBRA_CUEVAS);
	public static final Item MUSARANA_CUEVA_SPAWN_EGG = huevo("musarana_cueva", ModEntities.MUSARANA_CUEVA);
	public static final Item RATA_MONTE_SPAWN_EGG = huevo("rata_monte", ModEntities.RATA_MONTE);
	public static final Item CERDO_HORMIGUERO_SPAWN_EGG = huevo("cerdo_hormiguero", ModEntities.CERDO_HORMIGUERO);
	public static final Item LEOPARDO_SPAWN_EGG = huevo("leopardo", ModEntities.LEOPARDO);
	public static final Item OSO_NEGRO_SPAWN_EGG = huevo("oso_negro", ModEntities.OSO_NEGRO);
	public static final Item VARANO_ROCA_SPAWN_EGG = huevo("varano_roca", ModEntities.VARANO_ROCA);
	public static final Item MONSTRUO_GILA_SPAWN_EGG = huevo("monstruo_gila", ModEntities.MONSTRUO_GILA);
	public static final Item CHUCKWALLA_SPAWN_EGG = huevo("chuckwalla", ModEntities.CHUCKWALLA);
	public static final Item TUATARA_SPAWN_EGG = huevo("tuatara", ModEntities.TUATARA);
	public static final Item SALAMANDRA_FUEGO_SPAWN_EGG = huevo("salamandra_fuego", ModEntities.SALAMANDRA_FUEGO);
	public static final Item RANA_DARDO_SPAWN_EGG = huevo("rana_dardo", ModEntities.RANA_DARDO);
	public static final Item MARIQUITA_SPAWN_EGG = huevo("mariquita", ModEntities.MARIQUITA);
	public static final Item POLILLA_LUNA_SPAWN_EGG = huevo("polilla_luna", ModEntities.POLILLA_LUNA);
	public static final Item INSECTO_PALO_SPAWN_EGG = huevo("insecto_palo", ModEntities.INSECTO_PALO);
	public static final Item ESCARABAJO_PELOTERO_SPAWN_EGG = huevo("escarabajo_pelotero", ModEntities.ESCARABAJO_PELOTERO);
	public static final Item HORMIGA_CORTAHOJAS_SPAWN_EGG = huevo("hormiga_cortahojas", ModEntities.HORMIGA_CORTAHOJAS);
	public static final Item LUCIERNAGA_SPAWN_EGG = huevo("luciernaga", ModEntities.LUCIERNAGA);
	public static final Item TARANTULA_SPAWN_EGG = huevo("tarantula", ModEntities.TARANTULA);
	public static final Item ESTRELLA_MAR_SPAWN_EGG = huevo("estrella_mar", ModEntities.ESTRELLA_MAR);
	public static final Item PULPO_DUMBO_SPAWN_EGG = huevo("pulpo_dumbo", ModEntities.PULPO_DUMBO);
	public static final Item CANGREJO_HERRADURA_SPAWN_EGG = huevo("cangrejo_herradura", ModEntities.CANGREJO_HERRADURA);
	public static final Item CANGREJO_ARANA_SPAWN_EGG = huevo("cangrejo_arana", ModEntities.CANGREJO_ARANA);
	public static final Item NUTRIA_MARINA_SPAWN_EGG = huevo("nutria_marina", ModEntities.NUTRIA_MARINA);
	public static final Item GAMBA_MANTIS_SPAWN_EGG = huevo("gamba_mantis", ModEntities.GAMBA_MANTIS);
	public static final Item MORENA_SPAWN_EGG = huevo("morena", ModEntities.MORENA);
	public static final Item RAPE_ABISAL_SPAWN_EGG = huevo("rape_abisal", ModEntities.RAPE_ABISAL);
	public static final Item TIBURON_BALLENA_SPAWN_EGG = huevo("tiburon_ballena", ModEntities.TIBURON_BALLENA);
	public static final Item CACHALOTE_SPAWN_EGG = huevo("cachalote", ModEntities.CACHALOTE);
	public static final Item DRAGON_VOLADOR_SPAWN_EGG = huevo("dragon_volador", ModEntities.DRAGON_VOLADOR);
	public static final Item GAVIAL_SPAWN_EGG = huevo("gavial", ModEntities.GAVIAL);
	public static final Item BASILISCO_SPAWN_EGG = huevo("basilisco", ModEntities.BASILISCO);
	public static final Item GARZA_REAL_SPAWN_EGG = huevo("garza_real", ModEntities.GARZA_REAL);
	public static final Item KAKAPO_SPAWN_EGG = huevo("kakapo", ModEntities.KAKAPO);
	public static final Item AGUILA_ARPIA_SPAWN_EGG = huevo("aguila_arpia", ModEntities.AGUILA_ARPIA);
	public static final Item AVE_PARAISO_SPAWN_EGG = huevo("ave_paraiso", ModEntities.AVE_PARAISO);
	public static final Item URRACA_SPAWN_EGG = huevo("urraca", ModEntities.URRACA);
	public static final Item CALAO_SPAWN_EGG = huevo("calao", ModEntities.CALAO);
	public static final Item EMU_SPAWN_EGG = huevo("emu", ModEntities.EMU);
	public static final Item ZORRO_VOLADOR_SPAWN_EGG = huevo("zorro_volador", ModEntities.ZORRO_VOLADOR);
	public static final Item MUSARANA_ELEFANTE_SPAWN_EGG = huevo("musarana_elefante", ModEntities.MUSARANA_ELEFANTE);
	public static final Item LIRON_SPAWN_EGG = huevo("liron", ModEntities.LIRON);
	public static final Item MARTA_SPAWN_EGG = huevo("marta", ModEntities.MARTA);
	public static final Item TAMANDUA_SPAWN_EGG = huevo("tamandua", ModEntities.TAMANDUA);
	public static final Item TITI_EMPERADOR_SPAWN_EGG = huevo("titi_emperador", ModEntities.TITI_EMPERADOR);
	public static final Item MONO_NARIGUDO_SPAWN_EGG = huevo("mono_narigudo", ModEntities.MONO_NARIGUDO);
	public static final Item CIERVO_ALMIZCLERO_SPAWN_EGG = huevo("ciervo_almizclero", ModEntities.CIERVO_ALMIZCLERO);
	public static final Item DIK_DIK_SPAWN_EGG = huevo("dik_dik", ModEntities.DIK_DIK);
	public static final Item KUDU_SPAWN_EGG = huevo("kudu", ModEntities.KUDU);
	public static final Item BOGAVANTE_SPAWN_EGG = huevo("bogavante", ModEntities.BOGAVANTE);
	public static final Item SEPIA_SPAWN_EGG = huevo("sepia", ModEntities.SEPIA);
	public static final Item CABALLITO_MAR_SPAWN_EGG = huevo("caballito_mar", ModEntities.CABALLITO_MAR);
	public static final Item QUETZAL_SPAWN_EGG = huevo("quetzal", ModEntities.QUETZAL);
	public static final Item GRULLA_CORONADA_SPAWN_EGG = huevo("grulla_coronada", ModEntities.GRULLA_CORONADA);
	public static final Item ABUBILLA_SPAWN_EGG = huevo("abubilla", ModEntities.ABUBILLA);
	public static final Item LECHUZA_SPAWN_EGG = huevo("lechuza", ModEntities.LECHUZA);
	public static final Item BABIRUSA_SPAWN_EGG = huevo("babirusa", ModEntities.BABIRUSA);
	public static final Item BINTURONG_SPAWN_EGG = huevo("binturong", ModEntities.BINTURONG);
	public static final Item SAIGA_SPAWN_EGG = huevo("saiga", ModEntities.SAIGA);
	public static final Item FOSA_SPAWN_EGG = huevo("fosa", ModEntities.FOSA);
	public static final Item AYE_AYE_SPAWN_EGG = huevo("aye_aye", ModEntities.AYE_AYE);
	public static final Item JERBO_SPAWN_EGG = huevo("jerbo", ModEntities.JERBO);
	public static final Item CHINCHILLA_SPAWN_EGG = huevo("chinchilla", ModEntities.CHINCHILLA);
	public static final Item QUOKKA_SPAWN_EGG = huevo("quokka", ModEntities.QUOKKA);
	public static final Item CARACOL_GIGANTE_SPAWN_EGG = huevo("caracol_gigante", ModEntities.CARACOL_GIGANTE);
	public static final Item ESCARABAJO_HERCULES_SPAWN_EGG = huevo("escarabajo_hercules", ModEntities.ESCARABAJO_HERCULES);
	public static final Item MANTIS_SPAWN_EGG = huevo("mantis", ModEntities.MANTIS);
	public static final Item LIBELULA_SPAWN_EGG = huevo("libelula", ModEntities.LIBELULA);
	public static final Item MARIPOSA_SPAWN_EGG = huevo("mariposa", ModEntities.MARIPOSA);
	public static final Item CANGREJO_ERMITANO_SPAWN_EGG = huevo("cangrejo_ermitano", ModEntities.CANGREJO_ERMITANO);
	public static final Item TIBURON_MARTILLO_SPAWN_EGG = huevo("tiburon_martillo", ModEntities.TIBURON_MARTILLO);
	public static final Item BELUGA_SPAWN_EGG = huevo("beluga", ModEntities.BELUGA);
	public static final Item ELEFANTE_MARINO_SPAWN_EGG = huevo("elefante_marino", ModEntities.ELEFANTE_MARINO);
	public static final Item CUERVO_SPAWN_EGG = huevo("cuervo", ModEntities.CUERVO);
	public static final Item GAVIOTA_SPAWN_EGG = huevo("gaviota", ModEntities.GAVIOTA);
	public static final Item PAJARO_CARPINTERO_SPAWN_EGG = huevo("pajaro_carpintero", ModEntities.PAJARO_CARPINTERO);
	public static final Item CORRECAMINOS_SPAWN_EGG = huevo("correcaminos", ModEntities.CORRECAMINOS);
	public static final Item SECRETARIO_SPAWN_EGG = huevo("secretario", ModEntities.SECRETARIO);
	public static final Item PICOZAPATO_SPAWN_EGG = huevo("picozapato", ModEntities.PICOZAPATO);
	public static final Item TORTUGA_CAIMAN_SPAWN_EGG = huevo("tortuga_caiman", ModEntities.TORTUGA_CAIMAN);
	public static final Item DRAGON_BARBUDO_SPAWN_EGG = huevo("dragon_barbudo", ModEntities.DRAGON_BARBUDO);
	public static final Item LAGARTO_GORGUERA_SPAWN_EGG = huevo("lagarto_gorguera", ModEntities.LAGARTO_GORGUERA);
	public static final Item TARSIO_SPAWN_EGG = huevo("tarsio", ModEntities.TARSIO);
	public static final Item ORIX_SPAWN_EGG = huevo("orix", ModEntities.ORIX);
	public static final Item GINETA_SPAWN_EGG = huevo("gineta", ModEntities.GINETA);
	public static final Item MANUL_SPAWN_EGG = huevo("manul", ModEntities.MANUL);
	public static final Item GLOTON_SPAWN_EGG = huevo("gloton", ModEntities.GLOTON);
	public static final Item FACOQUERO_SPAWN_EGG = huevo("facoquero", ModEntities.FACOQUERO);
	public static final Item BUEY_ALMIZCLERO_SPAWN_EGG = huevo("buey_almizclero", ModEntities.BUEY_ALMIZCLERO);
	public static final Item GECO_CUEVA_SPAWN_EGG = huevo("geco_cueva", ModEntities.GECO_CUEVA);
	public static final Item GECO_TOKAY_SPAWN_EGG = huevo("geco_tokay", ModEntities.GECO_TOKAY);
	public static final Item GECO_LEOPARDO_SPAWN_EGG = huevo("geco_leopardo", ModEntities.GECO_LEOPARDO);
	public static final Item RATA_TOPO_DESNUDA_SPAWN_EGG = huevo("rata_topo_desnuda", ModEntities.RATA_TOPO_DESNUDA);
	public static final Item TOPO_NARIZ_ESTRELLADA_SPAWN_EGG = huevo("topo_nariz_estrellada", ModEntities.TOPO_NARIZ_ESTRELLADA);
	public static final Item MANTA_RAYA_SPAWN_EGG = huevo("manta_raya", ModEntities.MANTA_RAYA);
	public static final Item PIEL_LINCE = material("piel_lince");
	public static final Item ASTA_RENO = material("asta_reno");
	public static final Item PIEL_HIENA = material("piel_hiena");
	public static final Item PLUMA_PAVO_REAL = material("pluma_pavo_real");
	public static final Item PLUMA_BUHO = material("pluma_buho");
	public static final Item GARRA_OSO_HORMIGUERO = material("garra_oso_hormiguero");
	public static final Item PIEL_OSO_POLAR = material("piel_oso_polar");
	public static final Item PIEL_JAGUAR = material("piel_jaguar");
	public static final Item PLUMA_AVESTRUZ = material("pluma_avestruz");
	public static final Item HUEVO_AVESTRUZ = material("huevo_avestruz");
	public static final Item CARNE_RENO = comida("carne_reno", 4, 0.35F);
	public static final Item CARNE_RENO_COCINADA = comida("carne_reno_cocinada", 8, 0.8F);
	public static final Item CARNE_AVESTRUZ = comida("carne_avestruz", 3, 0.3F);
	public static final Item CARNE_AVESTRUZ_COCINADA = comida("carne_avestruz_cocinada", 7, 0.75F);
	public static final Item TORTILLA_AVESTRUZ = comida("tortilla_avestruz", 10, 0.9F);
	public static final Item PESCADO_ASADO = comida("pescado_asado", 5, 0.6F);

	// ---- peces: huevo, cubo y (si se come) pescado crudo de cada uno ----
	public static final java.util.Map<String, Item> CUBOS = new java.util.LinkedHashMap<>();
	public static final java.util.Map<String, Item> PESCADOS = new java.util.LinkedHashMap<>();
	private static final java.util.Map<String, float[]> COMESTIBLES = java.util.Map.ofEntries(
		java.util.Map.entry("atun", new float[] { 3, 0.3F }), java.util.Map.entry("sardina", new float[] { 1, 0.1F }),
		java.util.Map.entry("caballa", new float[] { 2, 0.2F }), java.util.Map.entry("pez_espada", new float[] { 3, 0.3F }),
		java.util.Map.entry("mero", new float[] { 3, 0.3F }), java.util.Map.entry("trucha", new float[] { 2, 0.2F }),
		java.util.Map.entry("carpa", new float[] { 2, 0.2F }), java.util.Map.entry("lucio", new float[] { 2, 0.2F }),
		java.util.Map.entry("perca", new float[] { 2, 0.2F }), java.util.Map.entry("siluro", new float[] { 3, 0.3F }),
		java.util.Map.entry("pirana", new float[] { 1, 0.1F }), java.util.Map.entry("anchoa", new float[] { 1, 0.1F }),
		java.util.Map.entry("lubina", new float[] { 2, 0.2F }), java.util.Map.entry("dorada", new float[] { 2, 0.2F }),
		java.util.Map.entry("merluza", new float[] { 2, 0.2F }), java.util.Map.entry("rape", new float[] { 3, 0.3F }),
		java.util.Map.entry("lenguado", new float[] { 2, 0.2F }), java.util.Map.entry("besugo", new float[] { 2, 0.2F }),
		java.util.Map.entry("salmonete", new float[] { 1, 0.1F }), java.util.Map.entry("barracuda", new float[] { 2, 0.2F }),
		java.util.Map.entry("anguila", new float[] { 2, 0.2F }), java.util.Map.entry("esturion", new float[] { 3, 0.3F }),
		java.util.Map.entry("tilapia", new float[] { 2, 0.2F }), java.util.Map.entry("arenque", new float[] { 1, 0.1F }),
		java.util.Map.entry("rodaballo", new float[] { 2, 0.2F }), java.util.Map.entry("lampuga", new float[] { 2, 0.2F }),
		java.util.Map.entry("pez_volador", new float[] { 1, 0.1F }), java.util.Map.entry("pez_ciego", new float[] { 1, 0.1F }), java.util.Map.entry("gamba_ciega", new float[] { 1, 0.1F }));
	static {
		for (java.util.Map.Entry<String, EntityType<es.animales.entity.Pez>> e : ModPeces.TODOS.entrySet()) {
			String id = e.getKey();
			huevo(id, e.getValue());
			CUBOS.put(id, registrarCon("cubo_" + id, p -> new net.minecraft.world.item.MobBucketItem(e.getValue(),
				net.minecraft.world.level.material.Fluids.WATER, SoundEvents.BUCKET_EMPTY_FISH, p),
				p -> p.stacksTo(1).component(DataComponents.BUCKET_ENTITY_DATA, net.minecraft.world.item.component.CustomData.EMPTY)));
			HERRAMIENTAS.add(CUBOS.get(id));
			float[] c = COMESTIBLES.get(id);
			if (c != null) {
				PESCADOS.put(id, comida("pescado_" + id, (int) c[0], c[1]));
			}
		}
	}


	private ModItems() {}

	private static Item registrar(final String name, final UnaryOperator<Item.Properties> props, final boolean esHuevo) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, AnimalesMod.id(name));
		Item.Properties p = props.apply(new Item.Properties()).setId(key);
		return Registry.register(BuiltInRegistries.ITEM, key, esHuevo ? new SpawnEggItem(p) : new Item(p));
	}

	private static Item registrarCon(final String name, final Function<Item.Properties, Item> fabrica, final UnaryOperator<Item.Properties> props) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, AnimalesMod.id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, fabrica.apply(props.apply(new Item.Properties()).setId(key)));
	}

	private static Item herramienta(final String name, final Function<Item.Properties, Item> fabrica, final UnaryOperator<Item.Properties> props) {
		Item i = registrarCon(name, fabrica, props);
		HERRAMIENTAS.add(i);
		return i;
	}

	private static Item arma(final String name, final Function<Item.Properties, Item> fabrica, final UnaryOperator<Item.Properties> props) {
		Item i = registrarCon(name, fabrica, props);
		COMBATE.add(i);
		return i;
	}

	/** Pieza de armadura con un atributo extra opcional (velocidad, aire bajo el agua...). */
	private static Item armadura(final String name, final ArmorMaterial mat, final ArmorType tipo, final Holder<Attribute> extra, final double valor) {
		return arma(name, Item::new, p -> {
			Item.Properties q = p.humanoidArmor(mat, tipo);
			if (extra != null) {
				ItemAttributeModifiers mods = mat.createAttributes(tipo).withModifierAdded(extra,
					new AttributeModifier(AnimalesMod.id(name), valor, extra == Attributes.MOVEMENT_SPEED
						? AttributeModifier.Operation.ADD_MULTIPLIED_BASE : AttributeModifier.Operation.ADD_VALUE),
					EquipmentSlotGroup.bySlot(tipo.getSlot()));
				q = q.attributes(mods);
			}
			return q;
		});
	}

	public static int piezasPuestas(final net.minecraft.world.entity.LivingEntity e, final Item... piezas) {
		int n = 0;
		for (EquipmentSlot s : new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET }) {
			ItemStack st = e.getItemBySlot(s);
			for (Item i : piezas) {
				if (st.is(i)) {
					n++;
				}
			}
		}
		return n;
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

	public static final ResourceKey<net.minecraft.world.item.CreativeModeTab> PESTANA =
		ResourceKey.create(Registries.CREATIVE_MODE_TAB, AnimalesMod.id("animales"));

	public static void init() {
		// pestaña propia en el modo creativo, con todo ordenado por tipo
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, PESTANA,
			net.minecraft.world.item.CreativeModeTab.builder(net.minecraft.world.item.CreativeModeTab.Row.TOP, 0)
				.title(net.minecraft.network.chat.Component.translatable("itemGroup.animales"))
				.icon(() -> new ItemStack(CUADERNO))
				.displayItems((params, out) -> {
					MATERIALES.forEach(out::accept);
					COMIDA.forEach(out::accept);
					HERRAMIENTAS.stream().filter(i -> !CUBOS.containsValue(i)).forEach(out::accept);
					COMBATE.forEach(out::accept);
					out.accept(MESA_CURTIDO);
					out.accept(PECERA);
					out.accept(FAROL_ESPELEOLOGO);
					out.accept(NASA);
					out.accept(COMEDERO);
					HUEVOS.forEach(out::accept);
					CUBOS.values().forEach(out::accept);
				})
				.build());
		// los huevos generadores también en la pestaña de huevos de Minecraft
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(tab -> HUEVOS.forEach(tab::accept));
	}
}
