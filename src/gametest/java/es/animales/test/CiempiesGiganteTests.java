package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CiempiesGigante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CiempiesGiganteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CiempiesGigante a = h.spawn(ModEntities.CIEMPIES_GIGANTE, POS);
		a.fijarVariante(1);
		CiempiesGigante cria = (CiempiesGigante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CiempiesGigante a = h.spawn(ModEntities.CIEMPIES_GIGANTE, POS);
		a.empezarAccion(CiempiesGigante.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CiempiesGigante.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
