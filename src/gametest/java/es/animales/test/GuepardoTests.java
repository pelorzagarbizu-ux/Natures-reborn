package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Guepardo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GuepardoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Guepardo a = h.spawn(ModEntities.GUEPARDO, POS);
		a.fijarVariante(1);
		Guepardo cria = (Guepardo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Guepardo a = h.spawn(ModEntities.GUEPARDO, POS);
		a.empezarAccion(Guepardo.REVOLCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Guepardo.REVOLCARSE, "termina sola");
			h.succeed();
		});
	}
}
