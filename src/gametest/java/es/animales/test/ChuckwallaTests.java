package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Chuckwalla;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class ChuckwallaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Chuckwalla a = h.spawn(ModEntities.CHUCKWALLA, POS);
		a.fijarVariante(1);
		Chuckwalla cria = (Chuckwalla) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Chuckwalla a = h.spawn(ModEntities.CHUCKWALLA, POS);
		a.empezarAccion(Chuckwalla.ASOLEARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Chuckwalla.ASOLEARSE, "termina sola");
			h.succeed();
		});
	}
}
