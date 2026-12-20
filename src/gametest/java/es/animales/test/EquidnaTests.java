package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Equidna;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class EquidnaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Equidna a = h.spawn(ModEntities.EQUIDNA, POS);
		a.fijarVariante(1);
		Equidna cria = (Equidna) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Equidna a = h.spawn(ModEntities.EQUIDNA, POS);
		a.empezarAccion(Equidna.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Equidna.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
