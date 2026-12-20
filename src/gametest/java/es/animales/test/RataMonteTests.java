package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.RataMonte;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class RataMonteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		RataMonte a = h.spawn(ModEntities.RATA_MONTE, POS);
		a.fijarVariante(1);
		RataMonte cria = (RataMonte) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		RataMonte a = h.spawn(ModEntities.RATA_MONTE, POS);
		a.empezarAccion(RataMonte.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != RataMonte.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
