package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Anaconda;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AnacondaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Anaconda a = h.spawn(ModEntities.ANACONDA, POS);
		a.fijarVariante(1);
		Anaconda cria = (Anaconda) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Anaconda a = h.spawn(ModEntities.ANACONDA, POS);
		a.empezarAccion(Anaconda.ENROSCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Anaconda.ENROSCARSE, "termina sola");
			h.succeed();
		});
	}
}
