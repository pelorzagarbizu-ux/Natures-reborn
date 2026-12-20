package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Lemur;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LemurTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Lemur a = h.spawn(ModEntities.LEMUR, POS);
		a.fijarVariante(1);
		Lemur cria = (Lemur) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Lemur a = h.spawn(ModEntities.LEMUR, POS);
		a.empezarAccion(Lemur.ALERTA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Lemur.ALERTA, "termina sola");
			h.succeed();
		});
	}
}
