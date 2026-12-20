package es.animales.port;

import java.util.Arrays;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

/** Mismos selectores de bioma que usaba la versión Fabric. */
public final class BiomeSelectors {
	private BiomeSelectors() {}

	public static Predicate<Holder<Biome>> tag(final TagKey<Biome> tag) {
		return h -> h.is(tag);
	}

	@SafeVarargs
	public static Predicate<Holder<Biome>> includeByKey(final ResourceKey<Biome>... claves) {
		final Set<ResourceKey<Biome>> set = Set.copyOf(Arrays.asList(claves));
		return h -> h.unwrapKey().map(set::contains).orElse(false);
	}
}
