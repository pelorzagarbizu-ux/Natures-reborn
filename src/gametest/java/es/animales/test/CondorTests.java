package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Condor;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CondorTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Condor a = h.spawn(ModEntities.CONDOR, POS);
		a.fijarVariante(1);
		Condor cria = (Condor) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Condor a = h.spawn(ModEntities.CONDOR, POS);
		a.empezarAccion(Condor.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Condor.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
