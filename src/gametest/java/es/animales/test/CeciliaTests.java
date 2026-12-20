package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Cecilia;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CeciliaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Cecilia a = h.spawn(ModEntities.CECILIA, POS);
		a.fijarVariante(1);
		Cecilia cria = (Cecilia) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Cecilia a = h.spawn(ModEntities.CECILIA, POS);
		a.empezarAccion(Cecilia.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Cecilia.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
