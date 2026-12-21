package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Coati;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CoatiTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Coati a = h.spawn(ModEntities.COATI, POS);
		a.fijarVariante(1);
		Coati cria = (Coati) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Coati a = h.spawn(ModEntities.COATI, POS);
		a.empezarAccion(Coati.ASEARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Coati.ASEARSE, "termina sola");
			h.succeed();
		});
	}
}
