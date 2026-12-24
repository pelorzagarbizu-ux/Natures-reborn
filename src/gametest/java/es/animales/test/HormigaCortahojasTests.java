package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.HormigaCortahojas;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class HormigaCortahojasTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		HormigaCortahojas a = h.spawn(ModEntities.HORMIGA_CORTAHOJAS, POS);
		a.fijarVariante(1);
		HormigaCortahojas cria = (HormigaCortahojas) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		HormigaCortahojas a = h.spawn(ModEntities.HORMIGA_CORTAHOJAS, POS);
		a.empezarAccion(HormigaCortahojas.TANTEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != HormigaCortahojas.TANTEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1600)
	public void llevaHojasAlNido(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.GRASS_BLOCK);
			}
		}
		h.setBlock(new BlockPos(5, 2, 5), net.minecraft.world.level.block.Blocks.OAK_LEAVES);
		HormigaCortahojas a = h.spawn(ModEntities.HORMIGA_CORTAHOJAS, new BlockPos(1, 2, 1));
		Corral.cerca(h, a, new BlockPos(3, 2, 3));
		h.onEachTick(() -> {
			if (h.getTick() % 20 == 0 && a.onGround()) {
				a.impaciente();
			}
		});
		h.succeedWhen(() -> h.assertTrue(a.viajes() > 0, "una hoja en casa"));
	}
}
