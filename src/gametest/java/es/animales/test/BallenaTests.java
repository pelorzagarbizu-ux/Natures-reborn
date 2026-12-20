package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Ballena;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BallenaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Ballena a = h.spawn(ModEntities.BALLENA, POS);
		a.fijarVariante(1);
		Ballena cria = (Ballena) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Ballena a = h.spawn(ModEntities.BALLENA, POS);
		a.empezarAccion(Ballena.ABRIR_BOCA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Ballena.ABRIR_BOCA, "termina sola");
			h.succeed();
		});
	}
}
