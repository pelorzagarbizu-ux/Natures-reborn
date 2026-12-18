package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Leon;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LeonTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Leon a = h.spawn(ModEntities.LEON, POS);
		a.fijarVariante(1);
		Leon cria = (Leon) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Leon a = h.spawn(ModEntities.LEON, POS);
		a.empezarAccion(Leon.REVOLCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Leon.REVOLCARSE, "termina sola");
			h.succeed();
		});
	}
}
