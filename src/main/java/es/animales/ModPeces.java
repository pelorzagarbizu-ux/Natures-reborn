package es.animales;

import es.animales.entity.Pez;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

/** Los 40 peces sencillos (generado por tools/gen a partir de peces_base.PECES). */
public final class ModPeces {
	public static final Map<String, EntityType<Pez>> TODOS = new LinkedHashMap<>();

	public static final EntityType<Pez> ATUN = pez("atun", 0.61F, 0.53F, 14);
	public static final EntityType<Pez> SARDINA = pez("sardina", 0.3F, 0.34F, 6);
	public static final EntityType<Pez> CABALLA = pez("caballa", 0.35F, 0.34F, 8);
	public static final EntityType<Pez> PEZ_ESPADA = pez("pez_espada", 0.61F, 0.46F, 14);
	public static final EntityType<Pez> PEZ_LUNA = pez("pez_luna", 0.35F, 0.78F, 8);
	public static final EntityType<Pez> PEZ_LEON = pez("pez_leon", 0.3F, 0.4F, 6);
	public static final EntityType<Pez> PEZ_PAYASO = pez("pez_payaso", 0.3F, 0.34F, 4);
	public static final EntityType<Pez> MERO = pez("mero", 0.52F, 0.53F, 12);
	public static final EntityType<Pez> TRUCHA = pez("trucha", 0.35F, 0.34F, 8);
	public static final EntityType<Pez> CARPA = pez("carpa", 0.35F, 0.4F, 8);
	public static final EntityType<Pez> LUCIO = pez("lucio", 0.52F, 0.34F, 12);
	public static final EntityType<Pez> PERCA = pez("perca", 0.31F, 0.4F, 7);
	public static final EntityType<Pez> SILURO = pez("siluro", 0.7F, 0.4F, 16);
	public static final EntityType<Pez> PIRANA = pez("pirana", 0.3F, 0.4F, 5);
	public static final EntityType<Pez> ANCHOA = pez("anchoa", 0.3F, 0.28F, 5);
	public static final EntityType<Pez> LUBINA = pez("lubina", 0.39F, 0.4F, 9);
	public static final EntityType<Pez> DORADA = pez("dorada", 0.35F, 0.46F, 8);
	public static final EntityType<Pez> MERLUZA = pez("merluza", 0.44F, 0.34F, 10);
	public static final EntityType<Pez> RAPE = pez("rape", 0.44F, 0.21F, 10);
	public static final EntityType<Pez> LENGUADO = pez("lenguado", 0.31F, 0.21F, 7);
	public static final EntityType<Pez> BESUGO = pez("besugo", 0.31F, 0.46F, 7);
	public static final EntityType<Pez> SALMONETE = pez("salmonete", 0.3F, 0.34F, 6);
	public static final EntityType<Pez> PEZ_CIRUJANO = pez("pez_cirujano", 0.3F, 0.46F, 6);
	public static final EntityType<Pez> PEZ_ANGEL = pez("pez_angel", 0.3F, 0.59F, 5);
	public static final EntityType<Pez> PEZ_LORO = pez("pez_loro", 0.39F, 0.46F, 9);
	public static final EntityType<Pez> BARRACUDA = pez("barracuda", 0.61F, 0.34F, 14);
	public static final EntityType<Pez> ANGUILA = pez("anguila", 0.79F, 0.28F, 18);
	public static final EntityType<Pez> ESTURION = pez("esturion", 0.7F, 0.34F, 16);
	public static final EntityType<Pez> TILAPIA = pez("tilapia", 0.31F, 0.46F, 7);
	public static final EntityType<Pez> CARPIN = pez("carpin", 0.3F, 0.34F, 4);
	public static final EntityType<Pez> KOI = pez("koi", 0.39F, 0.4F, 9);
	public static final EntityType<Pez> BETTA = pez("betta", 0.3F, 0.34F, 4);
	public static final EntityType<Pez> GUPPY = pez("guppy", 0.3F, 0.28F, 4);
	public static final EntityType<Pez> TETRA_NEON = pez("tetra_neon", 0.3F, 0.28F, 5);
	public static final EntityType<Pez> PEZ_MARIPOSA = pez("pez_mariposa", 0.3F, 0.46F, 5);
	public static final EntityType<Pez> PEZ_VOLADOR = pez("pez_volador", 0.31F, 0.28F, 7);
	public static final EntityType<Pez> ARENQUE = pez("arenque", 0.31F, 0.34F, 7);
	public static final EntityType<Pez> RODABALLO = pez("rodaballo", 0.31F, 0.21F, 7);
	public static final EntityType<Pez> PEZ_NAPOLEON = pez("pez_napoleon", 0.52F, 0.59F, 12);
	public static final EntityType<Pez> PEZ_CIEGO = pez("pez_ciego", 0.3F, 0.28F, 6);
	public static final EntityType<Pez> GAMBA_CIEGA = pez("gamba_ciega", 0.25F, 0.2F, 5);
	public static final EntityType<Pez> LAMPUGA = pez("lampuga", 0.44F, 0.46F, 10);

	private ModPeces() {}

	private static EntityType<Pez> pez(final String id, final float ancho, final float alto, final int largo) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, AnimalesMod.id(id));
		EntityType<Pez> t = Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
			FabricEntityType.Builder.createMob(Pez::new, MobCategory.WATER_AMBIENT,
					mob -> mob.spawnPlacement(SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
						WaterAnimal::checkSurfaceWaterAnimalSpawnRules).defaultAttributes(() -> Pez.atributos(id, largo)))
				.sized(ancho, alto).eyeHeight(alto * 0.65F).clientTrackingRange(4).build(key));
		Pez.ESPECIE.put(t, id);
		TODOS.put(id, t);
		return t;
	}

	@SafeVarargs
	private static Predicate<BiomeSelectionContext> oceano(final ResourceKey<net.minecraft.world.level.biome.Biome>... biomas) {
		return BiomeSelectors.includeByKey(biomas);
	}

	private static void aparece(final Predicate<BiomeSelectionContext> donde, final EntityType<Pez> tipo, final int peso, final int min, final int max) {
		BiomeModifications.addSpawn(donde, MobCategory.WATER_AMBIENT, tipo, peso * 20, Math.max(1, min * 3), Math.max(2, max * 3));
	}

	public static void init() {
		aparece(oceano(Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.OCEAN, Biomes.DEEP_OCEAN), ATUN, 7, 1, 1);
		aparece(oceano(Biomes.OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_OCEAN), SARDINA, 10, 3, 6);
		aparece(oceano(Biomes.OCEAN, Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN), CABALLA, 7, 3, 6);
		aparece(oceano(Biomes.DEEP_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), PEZ_ESPADA, 4, 1, 1);
		aparece(oceano(Biomes.DEEP_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.DEEP_COLD_OCEAN), PEZ_LUNA, 4, 1, 1);
		aparece(oceano(Biomes.WARM_OCEAN), PEZ_LEON, 10, 1, 1);
		aparece(oceano(Biomes.WARM_OCEAN), PEZ_PAYASO, 10, 3, 6);
		aparece(oceano(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN), MERO, 4, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.FROZEN_RIVER)), TRUCHA, 7, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.SWAMP)), CARPA, 7, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), LUCIO, 7, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), PERCA, 7, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.SWAMP)), SILURO, 4, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE).or(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP)), PIRANA, 10, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES, Biomes.DRIPSTONE_CAVES), PEZ_CIEGO, 10, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES, Biomes.DRIPSTONE_CAVES), GAMBA_CIEGA, 8, 3, 6);
		aparece(oceano(Biomes.OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.COLD_OCEAN), ANCHOA, 10, 3, 6);
		aparece(oceano(Biomes.OCEAN, Biomes.LUKEWARM_OCEAN).or(BiomeSelectors.includeByKey(Biomes.BEACH)), LUBINA, 7, 3, 6);
		aparece(oceano(Biomes.LUKEWARM_OCEAN, Biomes.OCEAN), DORADA, 7, 3, 6);
		aparece(oceano(Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.OCEAN), MERLUZA, 7, 3, 6);
		aparece(oceano(Biomes.DEEP_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_FROZEN_OCEAN), RAPE, 4, 1, 1);
		aparece(oceano(Biomes.OCEAN, Biomes.COLD_OCEAN), LENGUADO, 7, 1, 1);
		aparece(oceano(Biomes.OCEAN, Biomes.LUKEWARM_OCEAN), BESUGO, 7, 3, 6);
		aparece(oceano(Biomes.LUKEWARM_OCEAN, Biomes.WARM_OCEAN), SALMONETE, 10, 3, 6);
		aparece(oceano(Biomes.WARM_OCEAN), PEZ_CIRUJANO, 10, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE).or(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP)), PEZ_ANGEL, 10, 3, 6);
		aparece(oceano(Biomes.WARM_OCEAN), PEZ_LORO, 7, 3, 6);
		aparece(oceano(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN), BARRACUDA, 7, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.SWAMP)), ANGUILA, 7, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), ESTURION, 4, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.SWAMP)), TILAPIA, 7, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.SWAMP)), CARPIN, 10, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.CHERRY_GROVE, Biomes.RIVER), KOI, 7, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE).or(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP)), BETTA, 10, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE).or(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP)), GUPPY, 10, 3, 6);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE).or(BiomeSelectors.includeByKey(Biomes.MANGROVE_SWAMP)), TETRA_NEON, 10, 3, 6);
		aparece(oceano(Biomes.WARM_OCEAN), PEZ_MARIPOSA, 10, 3, 6);
		aparece(oceano(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN), PEZ_VOLADOR, 7, 3, 6);
		aparece(oceano(Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.FROZEN_OCEAN), ARENQUE, 7, 3, 6);
		aparece(oceano(Biomes.COLD_OCEAN, Biomes.OCEAN), RODABALLO, 7, 1, 1);
		aparece(oceano(Biomes.WARM_OCEAN), PEZ_NAPOLEON, 4, 1, 1);
		aparece(oceano(Biomes.WARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), LAMPUGA, 7, 1, 1);
	}
}
