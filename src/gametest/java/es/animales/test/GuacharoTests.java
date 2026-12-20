package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Guacharo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GuacharoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Guacharo a = h.spawn(ModEntities.GUACHARO, POS);
		a.fijarVariante(1);
		Guacharo cria = (Guacharo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Guacharo a = h.spawn(ModEntities.GUACHARO, POS);
		a.empezarAccion(Guacharo.ENCOGERSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Guacharo.ENCOGERSE, "termina sola");
			h.succeed();
		});
	}
}
