package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.NutriaMarina;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class NutriaMarinaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		NutriaMarina a = h.spawn(ModEntities.NUTRIA_MARINA, POS);
		a.fijarVariante(1);
		NutriaMarina cria = (NutriaMarina) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		NutriaMarina a = h.spawn(ModEntities.NUTRIA_MARINA, POS);
		a.empezarAccion(NutriaMarina.LIMPIARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != NutriaMarina.LIMPIARSE, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 800)
	public void subeYFlotaBocaArriba(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		NutriaMarina a = h.spawn(ModEntities.NUTRIA_MARINA, new BlockPos(3, 3, 3));
		h.succeedWhen(() -> h.assertTrue(a.flotando() && !a.isUnderWater(), "boca arriba y respirando"));
	}
}
