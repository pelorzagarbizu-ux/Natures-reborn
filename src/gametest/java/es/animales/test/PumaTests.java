package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Puma;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PumaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Puma a = h.spawn(ModEntities.PUMA, POS);
		a.fijarVariante(1);
		Puma cria = (Puma) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Puma a = h.spawn(ModEntities.PUMA, POS);
		a.empezarAccion(Puma.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Puma.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
