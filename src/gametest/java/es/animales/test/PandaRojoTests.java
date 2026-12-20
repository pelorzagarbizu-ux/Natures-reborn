package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.PandaRojo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PandaRojoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		PandaRojo a = h.spawn(ModEntities.PANDA_ROJO, POS);
		a.fijarVariante(1);
		PandaRojo cria = (PandaRojo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		PandaRojo a = h.spawn(ModEntities.PANDA_ROJO, POS);
		a.empezarAccion(PandaRojo.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != PandaRojo.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
