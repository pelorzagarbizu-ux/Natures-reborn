package es.animales;

import es.animales.entity.Erizo;
import es.animales.entity.Jabali;
import es.animales.entity.Tigre;
import es.animales.entity.Alce;
import es.animales.entity.Aguila;
import es.animales.entity.Mofeta;
import es.animales.entity.OsoPardo;
import es.animales.entity.LeopardoNieves;
import es.animales.entity.Serpiente;
import es.animales.entity.LoboArtico;
import es.animales.entity.CalamarGigante;
import es.animales.entity.Komodo;
import es.animales.entity.Ardilla;
import es.animales.entity.Foca;
import es.animales.entity.TortugaGigante;
import es.animales.entity.Bisonte;
import es.animales.entity.Hipopotamo;
import es.animales.entity.Tejon;
import es.animales.entity.Nutria;
import es.animales.entity.Flamenco;
import es.animales.entity.Koala;
import es.animales.entity.Canguro;
import es.animales.entity.Jirafa;
import java.util.function.Predicate;
import java.util.function.Supplier;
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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
	public static final EntityType<Erizo> ERIZO = animal("erizo", Erizo::new, MobCategory.CREATURE, 0.6F, 0.5F, Erizo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Jabali> JABALI = animal("jabali", Jabali::new, MobCategory.CREATURE, 1.0F, 1.0F, Jabali::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);

	public static final EntityType<Tigre> TIGRE = animal("tigre", Tigre::new, MobCategory.CREATURE, 1.3F, 1.25F, Tigre::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);

	public static final EntityType<Nutria> NUTRIA = animal("nutria", Nutria::new, MobCategory.CREATURE, 0.7F, 0.5F, Nutria::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Flamenco> FLAMENCO = animal("flamenco", Flamenco::new, MobCategory.CREATURE, 0.6F, 1.6F, Flamenco::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Koala> KOALA = animal("koala", Koala::new, MobCategory.CREATURE, 0.7F, 0.9F, Koala::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Canguro> CANGURO = animal("canguro", Canguro::new, MobCategory.CREATURE, 0.8F, 1.6F, Canguro::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Jirafa> JIRAFA = animal("jirafa", Jirafa::new, MobCategory.CREATURE, 1.2F, 3.0F, Jirafa::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Ardilla> ARDILLA = animal("ardilla", Ardilla::new, MobCategory.CREATURE, 0.45F, 0.5F, Ardilla::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Foca> FOCA = animal("foca", Foca::new, MobCategory.CREATURE, 0.9F, 0.6F, Foca::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<TortugaGigante> TORTUGA_GIGANTE = animal("tortuga_gigante", TortugaGigante::new, MobCategory.CREATURE, 1.0F, 1.0F, TortugaGigante::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Bisonte> BISONTE = animal("bisonte", Bisonte::new, MobCategory.CREATURE, 1.9F, 2.1F, Bisonte::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Hipopotamo> HIPOPOTAMO = animal("hipopotamo", Hipopotamo::new, MobCategory.CREATURE, 1.5F, 1.4F, Hipopotamo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Tejon> TEJON = animal("tejon", Tejon::new, MobCategory.CREATURE, 0.75F, 0.55F, Tejon::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Alce> ALCE = animal("alce", Alce::new, MobCategory.CREATURE, 1.4F, 2.5F, Alce::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<Aguila> AGUILA = animal("aguila", Aguila::new, MobCategory.CREATURE, 0.8F, 0.8F, Aguila::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Mofeta> MOFETA = animal("mofeta", Mofeta::new, MobCategory.CREATURE, 0.5F, 0.5F, Mofeta::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<OsoPardo> OSO_PARDO = animal("oso_pardo", OsoPardo::new, MobCategory.CREATURE, 1.4F, 1.4F, OsoPardo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Animal::checkAnimalSpawnRules);
	public static final EntityType<LeopardoNieves> LEOPARDO_NIEVES = animal("leopardo_nieves", LeopardoNieves::new, MobCategory.CREATURE, 1.0F, 1.0F, LeopardoNieves::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<Serpiente> SERPIENTE = animal("serpiente", Serpiente::new, MobCategory.CREATURE, 0.6F, 0.3F, Serpiente::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<LoboArtico> LOBO_ARTICO = animal("lobo_artico", LoboArtico::new, MobCategory.CREATURE, 0.8F, 0.9F, LoboArtico::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);
	public static final EntityType<CalamarGigante> CALAMAR_GIGANTE = animal("calamar_gigante", CalamarGigante::new, MobCategory.WATER_CREATURE, 1.4F, 1.0F, CalamarGigante::createAttributes,
		SpawnPlacementTypes.IN_WATER, ModEntities::reglasProfundo);
	public static final EntityType<Komodo> KOMODO = animal("komodo", Komodo::new, MobCategory.CREATURE, 0.9F, 0.6F, Komodo::createAttributes,
		SpawnPlacementTypes.ON_GROUND, Mob::checkMobSpawnRules);

	private ModEntities() {}

	/** El calamar gigante solo aparece en agua profunda, lejos de la superficie. */
	private static boolean reglasProfundo(final EntityType<CalamarGigante> tipo, final net.minecraft.world.level.ServerLevelAccessor nivel,
			final net.minecraft.world.entity.EntitySpawnReason razon, final net.minecraft.core.BlockPos pos, final net.minecraft.util.RandomSource rnd) {
		return nivel.getFluidState(pos).is(net.minecraft.tags.FluidTags.WATER) && pos.getY() < nivel.getSeaLevel() - 15;
	}

	private static <T extends Mob> EntityType<T> animal(final String name, final EntityType.EntityFactory<T> factory,
			final MobCategory cat, final float ancho, final float alto, final Supplier<AttributeSupplier.Builder> atributos,
			final SpawnPlacementType colocacion, final SpawnPlacements.SpawnPredicate<T> reglas) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, AnimalesMod.id(name));
		Heightmap.Types altura = colocacion == SpawnPlacementTypes.IN_WATER ? Heightmap.Types.OCEAN_FLOOR : Heightmap.Types.MOTION_BLOCKING_NO_LEAVES;
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key,
			FabricEntityType.Builder.createMob(factory, cat, mob -> mob.spawnPlacement(colocacion, altura, reglas).defaultAttributes(atributos))
				.sized(ancho, alto)
				.eyeHeight(alto * 0.8F)
				.clientTrackingRange(10)
				.build(key));
	}

	private static void aparece(final Predicate<BiomeSelectionContext> donde, final EntityType<?> tipo, final int peso, final int min, final int max) {
		BiomeModifications.addSpawn(donde, tipo.getCategory(), tipo, peso, min, max);
	}

	public static void init() {
		aparece(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW)), ERIZO, 8, 1, 3);
		aparece(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_TAIGA)), JABALI, 7, 2, 4);
		aparece(BiomeSelectors.tag(BiomeTags.IS_JUNGLE), TIGRE, 2, 1, 1);
		aparece(BiomeSelectors.tag(BiomeTags.IS_RIVER), NUTRIA, 6, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP), FLAMENCO, 8, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.SPARSE_JUNGLE, Biomes.SAVANNA_PLATEAU), KOALA, 5, 1, 2);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), CANGURO, 6, 2, 4);
		aparece(BiomeSelectors.tag(BiomeTags.IS_SAVANNA), JIRAFA, 5, 2, 3);
		aparece(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_TAIGA)), ARDILLA, 8, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_BEACH, Biomes.STONY_SHORE), FOCA, 8, 2, 4);
		aparece(BiomeSelectors.includeByKey(Biomes.BEACH), TORTUGA_GIGANTE, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SNOWY_PLAINS, Biomes.MEADOW), BISONTE, 5, 3, 6);
		aparece(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP), HIPOPOTAMO, 3, 1, 3);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.DARK_FOREST, Biomes.BIRCH_FOREST), TEJON, 5, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.TAIGA, Biomes.SNOWY_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA), ALCE, 4, 1, 2);
		aparece(BiomeSelectors.tag(BiomeTags.IS_MOUNTAIN).or(BiomeSelectors.includeByKey(Biomes.WINDSWEPT_HILLS)), AGUILA, 4, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.FOREST, Biomes.PLAINS, Biomes.FLOWER_FOREST), MOFETA, 4, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.TAIGA, Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA, Biomes.GROVE), OSO_PARDO, 3, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_SLOPES, Biomes.FROZEN_PEAKS, Biomes.JAGGED_PEAKS, Biomes.GROVE), LEOPARDO_NIEVES, 3, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS, Biomes.WOODED_BADLANDS), SERPIENTE, 6, 1, 2);
		aparece(BiomeSelectors.includeByKey(Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES, Biomes.SNOWY_TAIGA), LOBO_ARTICO, 4, 3, 5);
		aparece(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN), CALAMAR_GIGANTE, 2, 1, 1);
		aparece(BiomeSelectors.includeByKey(Biomes.SPARSE_JUNGLE, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA), KOMODO, 2, 1, 1);
	}
}
