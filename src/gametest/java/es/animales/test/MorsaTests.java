package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Morsa;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MorsaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Morsa a = h.spawn(ModEntities.MORSA, POS);
		a.fijarVariante(1);
		Morsa cria = (Morsa) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Morsa a = h.spawn(ModEntities.MORSA, POS);
		a.empezarAccion(Morsa.ABANICAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Morsa.ABANICAR, "termina sola");
			h.succeed();
		});
	}
}
