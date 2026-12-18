package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Avestruz;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AvestruzTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Avestruz a = h.spawn(ModEntities.AVESTRUZ, POS);
		a.fijarVariante(1);
		Avestruz cria = (Avestruz) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Avestruz a = h.spawn(ModEntities.AVESTRUZ, POS);
		a.empezarAccion(Avestruz.SACUDIRSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Avestruz.SACUDIRSE, "termina sola");
			h.succeed();
		});
	}
}
