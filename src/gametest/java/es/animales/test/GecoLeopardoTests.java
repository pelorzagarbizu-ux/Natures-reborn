package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.GecoLeopardo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GecoLeopardoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		GecoLeopardo a = h.spawn(ModEntities.GECO_LEOPARDO, POS);
		a.fijarVariante(1);
		GecoLeopardo cria = (GecoLeopardo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		GecoLeopardo a = h.spawn(ModEntities.GECO_LEOPARDO, POS);
		a.empezarAccion(GecoLeopardo.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != GecoLeopardo.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
