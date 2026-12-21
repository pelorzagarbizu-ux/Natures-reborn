package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.GrilloCueva;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GrilloCuevaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		GrilloCueva a = h.spawn(ModEntities.GRILLO_CUEVA, POS);
		a.fijarVariante(1);
		GrilloCueva cria = (GrilloCueva) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		GrilloCueva a = h.spawn(ModEntities.GRILLO_CUEVA, POS);
		a.empezarAccion(GrilloCueva.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != GrilloCueva.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
