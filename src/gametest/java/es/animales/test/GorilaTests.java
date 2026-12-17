package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Gorila;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GorilaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Gorila a = h.spawn(ModEntities.GORILA, POS);
		a.fijarVariante(2);
		Gorila cria = (Gorila) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Gorila a = h.spawn(ModEntities.GORILA, POS);
		a.empezarAccion(Gorila.NIDO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Gorila.NIDO, "termina sola");
			h.succeed();
		});
	}
}
