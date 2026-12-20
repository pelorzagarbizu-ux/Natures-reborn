package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Marmota;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MarmotaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Marmota a = h.spawn(ModEntities.MARMOTA, POS);
		a.fijarVariante(1);
		Marmota cria = (Marmota) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Marmota a = h.spawn(ModEntities.MARMOTA, POS);
		a.empezarAccion(Marmota.TUMBARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Marmota.TUMBARSE, "termina sola");
			h.succeed();
		});
	}
}
