package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CabraMontes;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CabraMontesTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CabraMontes a = h.spawn(ModEntities.CABRA_MONTES, POS);
		a.fijarVariante(1);
		CabraMontes cria = (CabraMontes) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CabraMontes a = h.spawn(ModEntities.CABRA_MONTES, POS);
		a.empezarAccion(CabraMontes.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CabraMontes.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
