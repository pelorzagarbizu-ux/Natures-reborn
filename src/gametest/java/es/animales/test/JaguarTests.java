package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Jaguar;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class JaguarTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Jaguar a = h.spawn(ModEntities.JAGUAR, POS);
		a.fijarVariante(1);
		Jaguar cria = (Jaguar) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Jaguar a = h.spawn(ModEntities.JAGUAR, POS);
		a.empezarAccion(Jaguar.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Jaguar.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
