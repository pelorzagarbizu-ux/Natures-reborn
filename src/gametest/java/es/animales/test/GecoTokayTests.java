package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.GecoTokay;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GecoTokayTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		GecoTokay a = h.spawn(ModEntities.GECO_TOKAY, POS);
		a.fijarVariante(1);
		GecoTokay cria = (GecoTokay) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		GecoTokay a = h.spawn(ModEntities.GECO_TOKAY, POS);
		a.empezarAccion(GecoTokay.AGAZAPARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != GecoTokay.AGAZAPARSE, "termina sola");
			h.succeed();
		});
	}
}
