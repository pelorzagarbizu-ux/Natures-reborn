package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Nu;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class NuTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Nu a = h.spawn(ModEntities.NU, POS);
		a.fijarVariante(1);
		Nu cria = (Nu) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Nu a = h.spawn(ModEntities.NU, POS);
		a.empezarAccion(Nu.REVOLCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Nu.REVOLCARSE, "termina sola");
			h.succeed();
		});
	}
}
