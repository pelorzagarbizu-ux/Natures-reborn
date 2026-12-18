package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Gacela;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GacelaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Gacela a = h.spawn(ModEntities.GACELA, POS);
		a.fijarVariante(1);
		Gacela cria = (Gacela) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Gacela a = h.spawn(ModEntities.GACELA, POS);
		a.empezarAccion(Gacela.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Gacela.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
