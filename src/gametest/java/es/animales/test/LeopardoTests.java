package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Leopardo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LeopardoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Leopardo a = h.spawn(ModEntities.LEOPARDO, POS);
		a.fijarVariante(1);
		Leopardo cria = (Leopardo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Leopardo a = h.spawn(ModEntities.LEOPARDO, POS);
		a.empezarAccion(Leopardo.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Leopardo.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
