package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Koala;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class KoalaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Koala a = h.spawn(ModEntities.KOALA, POS);
		a.fijarVariante(1);
		Koala cria = (Koala) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Koala a = h.spawn(ModEntities.KOALA, POS);
		a.empezarAccion(Koala.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Koala.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
