package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Cocodrilo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CocodriloTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Cocodrilo a = h.spawn(ModEntities.COCODRILO, POS);
		a.fijarVariante(1);
		Cocodrilo cria = (Cocodrilo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Cocodrilo a = h.spawn(ModEntities.COCODRILO, POS);
		a.empezarAccion(Cocodrilo.ALERTA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Cocodrilo.ALERTA, "termina sola");
			h.succeed();
		});
	}
}
