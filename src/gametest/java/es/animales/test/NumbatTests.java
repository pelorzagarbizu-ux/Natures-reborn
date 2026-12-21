package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Numbat;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class NumbatTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Numbat a = h.spawn(ModEntities.NUMBAT, POS);
		a.fijarVariante(1);
		Numbat cria = (Numbat) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Numbat a = h.spawn(ModEntities.NUMBAT, POS);
		a.empezarAccion(Numbat.SENTARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Numbat.SENTARSE, "termina sola");
			h.succeed();
		});
	}
}
