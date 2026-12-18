package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Camaleon;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CamaleonTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Camaleon a = h.spawn(ModEntities.CAMALEON, POS);
		a.fijarVariante(1);
		Camaleon cria = (Camaleon) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Camaleon a = h.spawn(ModEntities.CAMALEON, POS);
		a.empezarAccion(Camaleon.ESCANEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Camaleon.ESCANEAR, "termina sola");
			h.succeed();
		});
	}
}
