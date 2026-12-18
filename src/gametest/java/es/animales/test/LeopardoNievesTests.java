package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.LeopardoNieves;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LeopardoNievesTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		LeopardoNieves a = h.spawn(ModEntities.LEOPARDO_NIEVES, POS);
		a.fijarVariante(1);
		LeopardoNieves cria = (LeopardoNieves) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		LeopardoNieves a = h.spawn(ModEntities.LEOPARDO_NIEVES, POS);
		a.empezarAccion(LeopardoNieves.REVOLCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != LeopardoNieves.REVOLCARSE, "termina sola");
			h.succeed();
		});
	}
}
