package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Tapir;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TapirTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Tapir a = h.spawn(ModEntities.TAPIR, POS);
		a.fijarVariante(1);
		Tapir cria = (Tapir) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Tapir a = h.spawn(ModEntities.TAPIR, POS);
		a.empezarAccion(Tapir.OLFATEAR_AIRE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Tapir.OLFATEAR_AIRE, "termina sola");
			h.succeed();
		});
	}
}
