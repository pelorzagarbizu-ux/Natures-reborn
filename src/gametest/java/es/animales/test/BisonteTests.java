package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Bisonte;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BisonteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Bisonte a = h.spawn(ModEntities.BISONTE, POS);
		a.fijarVariante(2);
		Bisonte cria = (Bisonte) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Bisonte a = h.spawn(ModEntities.BISONTE, POS);
		a.empezarAccion(Bisonte.BRAMAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Bisonte.BRAMAR, "termina sola");
			h.succeed();
		});
	}
}
