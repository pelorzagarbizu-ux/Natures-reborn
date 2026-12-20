package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CerdoHormiguero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CerdoHormigueroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CerdoHormiguero a = h.spawn(ModEntities.CERDO_HORMIGUERO, POS);
		a.fijarVariante(1);
		CerdoHormiguero cria = (CerdoHormiguero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CerdoHormiguero a = h.spawn(ModEntities.CERDO_HORMIGUERO, POS);
		a.empezarAccion(CerdoHormiguero.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CerdoHormiguero.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
