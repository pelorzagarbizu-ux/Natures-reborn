package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.DemonioTasmania;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class DemonioTasmaniaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		DemonioTasmania a = h.spawn(ModEntities.DEMONIO_TASMANIA, POS);
		a.fijarVariante(1);
		DemonioTasmania cria = (DemonioTasmania) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		DemonioTasmania a = h.spawn(ModEntities.DEMONIO_TASMANIA, POS);
		a.empezarAccion(DemonioTasmania.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != DemonioTasmania.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
