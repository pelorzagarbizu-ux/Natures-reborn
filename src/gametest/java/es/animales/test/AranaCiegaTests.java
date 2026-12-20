package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.AranaCiega;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AranaCiegaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		AranaCiega a = h.spawn(ModEntities.ARANA_CIEGA, POS);
		a.fijarVariante(1);
		AranaCiega cria = (AranaCiega) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		AranaCiega a = h.spawn(ModEntities.ARANA_CIEGA, POS);
		a.empezarAccion(AranaCiega.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != AranaCiega.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
