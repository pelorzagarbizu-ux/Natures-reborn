package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Hiena;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class HienaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Hiena a = h.spawn(ModEntities.HIENA, POS);
		a.fijarVariante(1);
		Hiena cria = (Hiena) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Hiena a = h.spawn(ModEntities.HIENA, POS);
		a.empezarAccion(Hiena.REVOLCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Hiena.REVOLCARSE, "termina sola");
			h.succeed();
		});
	}
}
