package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.LoboCrin;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LoboCrinTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		LoboCrin a = h.spawn(ModEntities.LOBO_CRIN, POS);
		a.fijarVariante(1);
		LoboCrin cria = (LoboCrin) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		LoboCrin a = h.spawn(ModEntities.LOBO_CRIN, POS);
		a.empezarAccion(LoboCrin.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != LoboCrin.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
