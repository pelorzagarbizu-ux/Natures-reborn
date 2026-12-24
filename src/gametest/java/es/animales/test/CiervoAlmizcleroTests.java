package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CiervoAlmizclero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CiervoAlmizcleroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CiervoAlmizclero a = h.spawn(ModEntities.CIERVO_ALMIZCLERO, POS);
		a.fijarVariante(1);
		CiervoAlmizclero cria = (CiervoAlmizclero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CiervoAlmizclero a = h.spawn(ModEntities.CIERVO_ALMIZCLERO, POS);
		a.empezarAccion(CiervoAlmizclero.ESCARBAR_NIEVE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CiervoAlmizclero.ESCARBAR_NIEVE, "termina sola");
			h.succeed();
		});
	}
}
