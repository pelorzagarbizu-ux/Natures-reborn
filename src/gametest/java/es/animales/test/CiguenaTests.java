package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Ciguena;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CiguenaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Ciguena a = h.spawn(ModEntities.CIGUENA, POS);
		a.fijarVariante(1);
		Ciguena cria = (Ciguena) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Ciguena a = h.spawn(ModEntities.CIGUENA, POS);
		a.empezarAccion(Ciguena.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Ciguena.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
