package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.LoboIberico;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LoboIbericoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		LoboIberico a = h.spawn(ModEntities.LOBO_IBERICO, POS);
		a.fijarVariante(1);
		LoboIberico cria = (LoboIberico) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		LoboIberico a = h.spawn(ModEntities.LOBO_IBERICO, POS);
		a.empezarAccion(LoboIberico.REVOLCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != LoboIberico.REVOLCARSE, "termina sola");
			h.succeed();
		});
	}
}
