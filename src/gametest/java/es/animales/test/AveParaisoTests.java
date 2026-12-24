package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.AveParaiso;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AveParaisoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		AveParaiso a = h.spawn(ModEntities.AVE_PARAISO, POS);
		a.fijarVariante(1);
		AveParaiso cria = (AveParaiso) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		AveParaiso a = h.spawn(ModEntities.AVE_PARAISO, POS);
		a.empezarAccion(AveParaiso.PEINAR_EL_FUEGO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != AveParaiso.PEINAR_EL_FUEGO, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void bailaYAcaba(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		AveParaiso a = h.spawn(ModEntities.AVE_PARAISO, new BlockPos(2, 2, 3)), b = h.spawn(ModEntities.AVE_PARAISO, new BlockPos(4, 2, 3));
		h.runAfterDelay(5, () -> {
			a.bailar(b);
			h.assertTrue(a.bailando(), "a escena");
		});
		h.runAfterDelay(200, () -> {
			h.assertTrue(!a.bailando(), "telón");
			h.succeed();
		});
	}
}
