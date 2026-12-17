package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Jirafa;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class JirafaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Jirafa a = h.spawn(ModEntities.JIRAFA, POS);
		a.fijarVariante(2);
		Jirafa cria = (Jirafa) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Jirafa a = h.spawn(ModEntities.JIRAFA, POS);
		a.empezarAccion(Jirafa.LENGUA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Jirafa.LENGUA, "termina sola");
			h.succeed();
		});
	}
}
