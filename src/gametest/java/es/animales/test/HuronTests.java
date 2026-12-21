package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Huron;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class HuronTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Huron a = h.spawn(ModEntities.HURON, POS);
		a.fijarVariante(1);
		Huron cria = (Huron) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Huron a = h.spawn(ModEntities.HURON, POS);
		a.empezarAccion(Huron.ENROSCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Huron.ENROSCARSE, "termina sola");
			h.succeed();
		});
	}
}
