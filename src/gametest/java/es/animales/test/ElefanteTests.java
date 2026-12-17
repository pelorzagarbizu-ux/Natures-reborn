package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Elefante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class ElefanteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Elefante a = h.spawn(ModEntities.ELEFANTE, POS);
		a.fijarVariante(2);
		Elefante cria = (Elefante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Elefante a = h.spawn(ModEntities.ELEFANTE, POS);
		a.empezarAccion(Elefante.POLVO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Elefante.POLVO, "termina sola");
			h.succeed();
		});
	}
}
