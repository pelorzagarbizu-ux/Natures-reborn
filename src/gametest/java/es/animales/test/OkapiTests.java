package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Okapi;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OkapiTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Okapi a = h.spawn(ModEntities.OKAPI, POS);
		a.fijarVariante(1);
		Okapi cria = (Okapi) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Okapi a = h.spawn(ModEntities.OKAPI, POS);
		a.empezarAccion(Okapi.ACICALAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Okapi.ACICALAR, "termina sola");
			h.succeed();
		});
	}
}
