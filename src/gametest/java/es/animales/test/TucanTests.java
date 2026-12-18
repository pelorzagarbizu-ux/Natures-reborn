package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Tucan;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TucanTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Tucan a = h.spawn(ModEntities.TUCAN, POS);
		a.fijarVariante(1);
		Tucan cria = (Tucan) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Tucan a = h.spawn(ModEntities.TUCAN, POS);
		a.empezarAccion(Tucan.DORMITAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Tucan.DORMITAR, "termina sola");
			h.succeed();
		});
	}
}
