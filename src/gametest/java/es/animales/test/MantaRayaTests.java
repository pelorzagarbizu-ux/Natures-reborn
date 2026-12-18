package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MantaRaya;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MantaRayaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MantaRaya a = h.spawn(ModEntities.MANTA_RAYA, POS);
		a.fijarVariante(1);
		MantaRaya cria = (MantaRaya) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MantaRaya a = h.spawn(ModEntities.MANTA_RAYA, POS);
		a.empezarAccion(MantaRaya.CURIOSEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MantaRaya.CURIOSEAR, "termina sola");
			h.succeed();
		});
	}
}
