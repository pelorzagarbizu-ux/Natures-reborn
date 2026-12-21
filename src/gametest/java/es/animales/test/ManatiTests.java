package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Manati;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class ManatiTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Manati a = h.spawn(ModEntities.MANATI, POS);
		a.fijarVariante(1);
		Manati cria = (Manati) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Manati a = h.spawn(ModEntities.MANATI, POS);
		a.empezarAccion(Manati.RASCARSE_ALETA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Manati.RASCARSE_ALETA, "termina sola");
			h.succeed();
		});
	}
}
