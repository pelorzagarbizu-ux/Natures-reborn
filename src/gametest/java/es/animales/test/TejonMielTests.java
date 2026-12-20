package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.TejonMiel;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TejonMielTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		TejonMiel a = h.spawn(ModEntities.TEJON_MIEL, POS);
		a.fijarVariante(1);
		TejonMiel cria = (TejonMiel) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		TejonMiel a = h.spawn(ModEntities.TEJON_MIEL, POS);
		a.empezarAccion(TejonMiel.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != TejonMiel.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
