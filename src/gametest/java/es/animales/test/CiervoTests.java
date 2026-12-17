package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Ciervo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CiervoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Ciervo a = h.spawn(ModEntities.CIERVO, POS);
		a.fijarVariante(1);
		Ciervo cria = (Ciervo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Ciervo a = h.spawn(ModEntities.CIERVO, POS);
		a.empezarAccion(Ciervo.SACUDIRSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Ciervo.SACUDIRSE, "termina sola");
			h.succeed();
		});
	}
}
