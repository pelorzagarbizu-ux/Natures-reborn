package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.SalamandraCueva;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SalamandraCuevaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		SalamandraCueva a = h.spawn(ModEntities.SALAMANDRA_CUEVA, POS);
		a.fijarVariante(1);
		SalamandraCueva cria = (SalamandraCueva) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		SalamandraCueva a = h.spawn(ModEntities.SALAMANDRA_CUEVA, POS);
		a.empezarAccion(SalamandraCueva.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != SalamandraCueva.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
