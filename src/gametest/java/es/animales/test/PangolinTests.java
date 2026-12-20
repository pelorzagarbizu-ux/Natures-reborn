package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Pangolin;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PangolinTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Pangolin a = h.spawn(ModEntities.PANGOLIN, POS);
		a.fijarVariante(1);
		Pangolin cria = (Pangolin) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Pangolin a = h.spawn(ModEntities.PANGOLIN, POS);
		a.empezarAccion(Pangolin.ALERTA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Pangolin.ALERTA, "termina sola");
			h.succeed();
		});
	}
}
