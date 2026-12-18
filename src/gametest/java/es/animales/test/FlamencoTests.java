package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Flamenco;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class FlamencoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Flamenco a = h.spawn(ModEntities.FLAMENCO, POS);
		a.fijarVariante(1);
		Flamenco cria = (Flamenco) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Flamenco a = h.spawn(ModEntities.FLAMENCO, POS);
		a.empezarAccion(Flamenco.GRAZNAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Flamenco.GRAZNAR, "termina sola");
			h.succeed();
		});
	}
}
