package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Yak;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class YakTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Yak a = h.spawn(ModEntities.YAK, POS);
		a.fijarVariante(1);
		Yak cria = (Yak) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Yak a = h.spawn(ModEntities.YAK, POS);
		a.empezarAccion(Yak.HOZAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Yak.HOZAR, "termina sola");
			h.succeed();
		});
	}
}
