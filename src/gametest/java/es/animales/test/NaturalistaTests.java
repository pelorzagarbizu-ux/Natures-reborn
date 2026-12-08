package es.animales.test;

import es.animales.ModAldeanos;
import es.animales.ModBlocks;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.entity.npc.villager.Villager;

/** Pruebas del aldeano naturalista: existe el oficio, la pecera es su puesto y tiene intercambios en cada nivel. */
public class NaturalistaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest(maxTicks = 20)
	public void elNaturalistaExisteYTrabajaEnLaPecera(final GameTestHelper h) {
		h.assertTrue(BuiltInRegistries.VILLAGER_PROFESSION.containsKey(ModAldeanos.NATURALISTA.identifier()), "existe el oficio");
		h.assertTrue(PoiTypes.forState(ModBlocks.PECERA.defaultBlockState()).map(p -> p.is(ModAldeanos.PUESTO)).orElse(false),
			"la pecera es su puesto de trabajo");
		var sets = h.getLevel().registryAccess().lookupOrThrow(Registries.TRADE_SET);
		for (int n = 1; n <= 5; n++) {
			h.assertTrue(sets.get(net.minecraft.resources.ResourceKey.create(Registries.TRADE_SET, es.animales.AnimalesMod.id("naturalista/level_" + n))).isPresent(),
				"hay intercambios de nivel " + n);
		}
		h.succeed();
	}

	@GameTest(maxTicks = 20)
	public void elNaturalistaOfreceCosas(final GameTestHelper h) {
		@SuppressWarnings("unchecked")
		EntityType<Villager> tipo = (EntityType<Villager>) BuiltInRegistries.ENTITY_TYPE.getValue(net.minecraft.resources.Identifier.withDefaultNamespace("villager"));
		Villager v = h.spawn(tipo, POS);
		var prof = BuiltInRegistries.VILLAGER_PROFESSION.getOrThrow(ModAldeanos.NATURALISTA);
		v.setVillagerData(v.getVillagerData().withProfession(prof));
		h.assertTrue(!v.getOffers().isEmpty(), "el naturalista tiene ofertas (" + v.getOffers().size() + ")");
		h.succeed();
	}
}
