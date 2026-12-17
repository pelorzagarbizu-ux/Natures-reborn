package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Alce;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AlceTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Alce a = h.spawn(ModEntities.ALCE, POS);
		a.fijarVariante(2);
		Alce cria = (Alce) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Alce a = h.spawn(ModEntities.ALCE, POS);
		a.empezarAccion(Alce.SACUDIRSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Alce.SACUDIRSE, "termina sola");
			h.succeed();
		});
	}
}
