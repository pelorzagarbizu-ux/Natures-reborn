package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Frailecillo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class FrailecilloTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Frailecillo a = h.spawn(ModEntities.FRAILECILLO, POS);
		a.fijarVariante(1);
		Frailecillo cria = (Frailecillo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Frailecillo a = h.spawn(ModEntities.FRAILECILLO, POS);
		a.empezarAccion(Frailecillo.ERGUIRSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Frailecillo.ERGUIRSE, "termina sola");
			h.succeed();
		});
	}
}
