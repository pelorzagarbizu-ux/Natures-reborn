package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.GarzaReal;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GarzaRealTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		GarzaReal a = h.spawn(ModEntities.GARZA_REAL, POS);
		a.fijarVariante(1);
		GarzaReal cria = (GarzaReal) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		GarzaReal a = h.spawn(ModEntities.GARZA_REAL, POS);
		a.empezarAccion(GarzaReal.GRAZNAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != GarzaReal.GRAZNAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1600)
	public void pescaEnLaOrilla(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 4; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde || x < 3 ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		GarzaReal g = h.spawn(ModEntities.GARZA_REAL, new BlockPos(1, 4, 3));
		g.saltarEspera();
		Corral.cerca(h, g, new BlockPos(1, 4, 3));
		h.onEachTick(() -> {
			if (h.getTick() % 100 == 0) {
				g.saltarEspera();
			}
		});
		h.succeedWhen(() -> h.assertTrue(g.pescando(), "de piedra"));
	}
}
