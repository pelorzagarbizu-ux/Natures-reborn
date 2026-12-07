package es.animales;

import es.animales.entity.Erizo;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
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
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public final class ModEntities {
	public static final ResourceKey<EntityType<?>> ERIZO_KEY = key("erizo");

	public static final EntityType<Erizo> ERIZO = Registry.register(BuiltInRegistries.ENTITY_TYPE, ERIZO_KEY,
		FabricEntityType.Builder.createMob(Erizo::new, MobCategory.CREATURE, mob -> mob
				.spawnPlacement(SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules)
				.defaultAttributes(Erizo::createAttributes))
			.sized(0.6F, 0.5F)
			.eyeHeight(0.3F)
			.clientTrackingRange(10)
			.build(ERIZO_KEY));

	private ModEntities() {}

	private static ResourceKey<EntityType<?>> key(final String name) {
		return ResourceKey.create(Registries.ENTITY_TYPE, AnimalesMod.id(name));
	}

	public static void init() {
		BiomeModifications.addSpawn(
			BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.MEADOW)),
			MobCategory.CREATURE, ERIZO, 8, 1, 3);
	}
}
