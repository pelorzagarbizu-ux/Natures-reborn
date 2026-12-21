package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Mandril;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MandrilTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Mandril a = h.spawn(ModEntities.MANDRIL, POS);
		a.fijarVariante(1);
		Mandril cria = (Mandril) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Mandril a = h.spawn(ModEntities.MANDRIL, POS);
		a.empezarAccion(Mandril.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Mandril.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
