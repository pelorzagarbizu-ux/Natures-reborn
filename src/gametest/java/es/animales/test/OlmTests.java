package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Olm;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OlmTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Olm a = h.spawn(ModEntities.OLM, POS);
		a.fijarVariante(1);
		Olm cria = (Olm) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Olm a = h.spawn(ModEntities.OLM, POS);
		a.empezarAccion(Olm.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Olm.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
