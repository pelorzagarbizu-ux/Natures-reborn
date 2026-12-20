package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.SapoPartero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SapoParteroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		SapoPartero a = h.spawn(ModEntities.SAPO_PARTERO, POS);
		a.fijarVariante(1);
		SapoPartero cria = (SapoPartero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		SapoPartero a = h.spawn(ModEntities.SAPO_PARTERO, POS);
		a.empezarAccion(SapoPartero.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != SapoPartero.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
