package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.LoboArtico;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LoboArticoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		LoboArtico a = h.spawn(ModEntities.LOBO_ARTICO, POS);
		a.fijarVariante(1);
		LoboArtico cria = (LoboArtico) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		LoboArtico a = h.spawn(ModEntities.LOBO_ARTICO, POS);
		a.empezarAccion(LoboArtico.REVOLCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != LoboArtico.REVOLCARSE, "termina sola");
			h.succeed();
		});
	}
}
