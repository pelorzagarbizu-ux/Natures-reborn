package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Rinoceronte;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class RinoceronteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Rinoceronte a = h.spawn(ModEntities.RINOCERONTE, POS);
		a.fijarVariante(2);
		Rinoceronte cria = (Rinoceronte) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Rinoceronte a = h.spawn(ModEntities.RINOCERONTE, POS);
		a.empezarAccion(Rinoceronte.BARRO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Rinoceronte.BARRO, "termina sola");
			h.succeed();
		});
	}
}
