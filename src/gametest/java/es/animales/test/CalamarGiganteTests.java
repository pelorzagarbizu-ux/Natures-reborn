package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CalamarGigante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CalamarGiganteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CalamarGigante a = h.spawn(ModEntities.CALAMAR_GIGANTE, POS);
		a.fijarVariante(1);
		CalamarGigante cria = (CalamarGigante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CalamarGigante a = h.spawn(ModEntities.CALAMAR_GIGANTE, POS);
		a.empezarAccion(CalamarGigante.MIRAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CalamarGigante.MIRAR, "termina sola");
			h.succeed();
		});
	}
}
