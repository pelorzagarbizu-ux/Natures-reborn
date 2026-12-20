package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Capibara;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CapibaraTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Capibara a = h.spawn(ModEntities.CAPIBARA, POS);
		a.fijarVariante(1);
		Capibara cria = (Capibara) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Capibara a = h.spawn(ModEntities.CAPIBARA, POS);
		a.empezarAccion(Capibara.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Capibara.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
