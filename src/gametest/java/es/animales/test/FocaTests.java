package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Foca;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class FocaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Foca a = h.spawn(ModEntities.FOCA, POS);
		a.fijarVariante(1);
		Foca cria = (Foca) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Foca a = h.spawn(ModEntities.FOCA, POS);
		a.empezarAccion(Foca.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Foca.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
