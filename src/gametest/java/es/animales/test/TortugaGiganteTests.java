package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.TortugaGigante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TortugaGiganteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		TortugaGigante a = h.spawn(ModEntities.TORTUGA_GIGANTE, POS);
		a.fijarVariante(1);
		TortugaGigante cria = (TortugaGigante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		TortugaGigante a = h.spawn(ModEntities.TORTUGA_GIGANTE, POS);
		a.empezarAccion(TortugaGigante.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != TortugaGigante.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
