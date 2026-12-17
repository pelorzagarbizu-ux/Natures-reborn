package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Bufalo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BufaloTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Bufalo a = h.spawn(ModEntities.BUFALO, POS);
		a.fijarVariante(2);
		Bufalo cria = (Bufalo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Bufalo a = h.spawn(ModEntities.BUFALO, POS);
		a.empezarAccion(Bufalo.RUMIAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Bufalo.RUMIAR, "termina sola");
			h.succeed();
		});
	}
}
