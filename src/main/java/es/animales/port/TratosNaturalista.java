package es.animales.port;

import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.BasicItemListing;

/** Intercambios del aldeano naturalista (generado desde los datos de la versión 26.3). */
public final class TratosNaturalista {
	private TratosNaturalista() {}

	private static VillagerTrades.ItemListing trato(final String pide, final int nPide, final String da, final int nDa, final int usos, final int xp, final float desc) {
		return new BasicItemListing(new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(pide)), nPide),
			new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse(da)), nDa), usos, xp, desc);
	}

	public static List<VillagerTrades.ItemListing> nivel(final int n) {
		return switch (n) {
		case 1 -> java.util.List.of(
			trato("animales:grillo", 10, "minecraft:emerald", 1, 16, 2, 0.05F),
			trato("animales:gusano", 10, "minecraft:emerald", 1, 16, 2, 0.05F),
			trato("minecraft:emerald", 3, "animales:cuaderno", 1, 6, 5, 0.05F),
			trato("minecraft:emerald", 2, "animales:comedero", 1, 8, 3, 0.05F)),
		case 2 -> java.util.List.of(
			trato("animales:pluma_aguila", 4, "minecraft:emerald", 1, 12, 10, 0.05F),
			trato("animales:pluma_pavo_real", 3, "minecraft:emerald", 1, 12, 10, 0.05F),
			trato("animales:pluma_condor", 3, "minecraft:emerald", 1, 12, 10, 0.05F),
			trato("minecraft:emerald", 4, "animales:silbato", 1, 6, 8, 0.05F),
			trato("minecraft:emerald", 3, "animales:collar", 1, 8, 8, 0.05F)),
		case 3 -> java.util.List.of(
			trato("animales:asta_ciervo", 1, "minecraft:emerald", 2, 10, 15, 0.05F),
			trato("animales:asta_reno", 1, "minecraft:emerald", 2, 10, 15, 0.05F),
			trato("animales:escama_pangolin", 4, "minecraft:emerald", 1, 12, 15, 0.05F),
			trato("animales:pua_puercoespin", 6, "minecraft:emerald", 1, 12, 15, 0.05F),
			trato("minecraft:emerald", 6, "animales:prismaticos", 1, 4, 15, 0.05F),
			trato("minecraft:emerald", 5, "animales:jaula", 1, 4, 15, 0.05F)),
		case 4 -> java.util.List.of(
			trato("minecraft:emerald", 8, "animales:guante_cetreria", 1, 3, 20, 0.05F),
			trato("minecraft:emerald", 4, "animales:nasa", 1, 6, 20, 0.05F),
			trato("minecraft:emerald", 3, "animales:pecera", 1, 6, 20, 0.05F),
			trato("animales:gelatina_medusa", 4, "minecraft:emerald", 1, 12, 20, 0.05F)),
		case 5 -> java.util.List.of(
			trato("minecraft:emerald", 24, "animales:colibri_spawn_egg", 1, 2, 30, 0.05F),
			trato("minecraft:emerald", 24, "animales:kiwi_spawn_egg", 1, 2, 30, 0.05F),
			trato("minecraft:emerald", 28, "animales:lemur_spawn_egg", 1, 2, 30, 0.05F),
			trato("minecraft:emerald", 28, "animales:fenec_spawn_egg", 1, 2, 30, 0.05F),
			trato("minecraft:emerald", 32, "animales:colmillo_narval", 1, 1, 30, 0.05F)),
			default -> List.of();
		};
	}
}
