package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MartinPescador;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MartinPescadorTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MartinPescador a = h.spawn(ModEntities.MARTIN_PESCADOR, POS);
		a.fijarVariante(1);
		MartinPescador cria = (MartinPescador) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MartinPescador a = h.spawn(ModEntities.MARTIN_PESCADOR, POS);
		a.empezarAccion(MartinPescador.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MartinPescador.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
