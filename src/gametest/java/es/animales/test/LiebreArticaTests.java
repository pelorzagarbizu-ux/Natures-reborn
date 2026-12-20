package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.LiebreArtica;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LiebreArticaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		LiebreArtica a = h.spawn(ModEntities.LIEBRE_ARTICA, POS);
		a.fijarVariante(1);
		LiebreArtica cria = (LiebreArtica) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		LiebreArtica a = h.spawn(ModEntities.LIEBRE_ARTICA, POS);
		a.empezarAccion(LiebreArtica.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != LiebreArtica.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
