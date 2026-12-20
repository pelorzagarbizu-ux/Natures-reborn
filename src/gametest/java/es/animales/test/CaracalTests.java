package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Caracal;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CaracalTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Caracal a = h.spawn(ModEntities.CARACAL, POS);
		a.fijarVariante(1);
		Caracal cria = (Caracal) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Caracal a = h.spawn(ModEntities.CARACAL, POS);
		a.empezarAccion(Caracal.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Caracal.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
