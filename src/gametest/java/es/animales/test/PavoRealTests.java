package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.PavoReal;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PavoRealTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		PavoReal a = h.spawn(ModEntities.PAVO_REAL, POS);
		a.fijarVariante(1);
		PavoReal cria = (PavoReal) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		PavoReal a = h.spawn(ModEntities.PAVO_REAL, POS);
		a.empezarAccion(PavoReal.GRITAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != PavoReal.GRITAR, "termina sola");
			h.succeed();
		});
	}
}
