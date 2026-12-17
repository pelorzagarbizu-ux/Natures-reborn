package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Cebra;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CebraTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Cebra a = h.spawn(ModEntities.CEBRA, POS);
		a.fijarVariante(2);
		Cebra cria = (Cebra) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Cebra a = h.spawn(ModEntities.CEBRA, POS);
		a.empezarAccion(Cebra.SIESTA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Cebra.SIESTA, "termina sola");
			h.succeed();
		});
	}
}
