package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Puercoespin;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PuercoespinTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Puercoespin a = h.spawn(ModEntities.PUERCOESPIN, POS);
		a.fijarVariante(1);
		Puercoespin cria = (Puercoespin) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Puercoespin a = h.spawn(ModEntities.PUERCOESPIN, POS);
		a.empezarAccion(Puercoespin.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Puercoespin.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
