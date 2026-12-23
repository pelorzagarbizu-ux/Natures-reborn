package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.TiburonMartillo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TiburonMartilloTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		TiburonMartillo a = h.spawn(ModEntities.TIBURON_MARTILLO, POS);
		a.fijarVariante(1);
		TiburonMartillo cria = (TiburonMartillo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		TiburonMartillo a = h.spawn(ModEntities.TIBURON_MARTILLO, POS);
		a.empezarAccion(TiburonMartillo.BARRER_EL_FONDO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != TiburonMartillo.BARRER_EL_FONDO, "termina sola");
			h.succeed();
		});
	}
}
