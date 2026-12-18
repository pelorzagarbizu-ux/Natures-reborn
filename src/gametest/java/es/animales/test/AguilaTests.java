package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Aguila;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AguilaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Aguila a = h.spawn(ModEntities.AGUILA, POS);
		a.fijarVariante(1);
		Aguila cria = (Aguila) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Aguila a = h.spawn(ModEntities.AGUILA, POS);
		a.empezarAccion(Aguila.DORMIR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Aguila.DORMIR, "termina sola");
			h.succeed();
		});
	}
}
