package es.animales.port;

import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;

/** Dónde aparece cada animal. Un solo modificador de biomas recorre la lista (peso x5 y grupos x2: aparecen muchísimo más). */
public final class Spawns implements BiomeModifier {
	public static final Spawns INSTANCIA = new Spawns();
	public static final MapCodec<Spawns> CODEC = MapCodec.unit(INSTANCIA);

	private record Entrada(Predicate<Holder<Biome>> donde, EntityType<?> tipo, MobCategory cat, int peso, int min, int max) {}

	private static final List<Entrada> LISTA = new ArrayList<>();

	public static void add(final Predicate<Holder<Biome>> donde, final MobCategory cat, final EntityType<?> tipo, final int peso, final int min, final int max) {
		LISTA.add(new Entrada(donde, tipo, cat, peso * 5, Math.max(1, min * 2), Math.max(1, max * 2)));
	}

	@Override
	public void modify(final Holder<Biome> biome, final Phase phase, final ModifiableBiomeInfo.BiomeInfo.Builder builder) {
		if (phase != Phase.ADD) {
			return;
		}
		for (Entrada e : LISTA) {
			if (e.donde().test(biome)) {
				builder.getMobSpawnSettings().addSpawn(e.cat(), new MobSpawnSettings.SpawnerData(e.tipo(), e.peso(), e.min(), e.max()));
			}
		}
	}

	@Override
	public MapCodec<? extends BiomeModifier> codec() {
		return CODEC;
	}
}
