package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Kiwi;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class KiwiTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Kiwi a = h.spawn(ModEntities.KIWI, POS);
		a.fijarVariante(1);
		Kiwi cria = (Kiwi) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Kiwi a = h.spawn(ModEntities.KIWI, POS);
		a.empezarAccion(Kiwi.SACUDIR_PLUMAS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Kiwi.SACUDIR_PLUMAS, "termina sola");
			h.succeed();
		});
	}
}
