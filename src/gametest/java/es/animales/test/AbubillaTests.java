package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Abubilla;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AbubillaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Abubilla a = h.spawn(ModEntities.ABUBILLA, POS);
		a.fijarVariante(1);
		Abubilla cria = (Abubilla) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Abubilla a = h.spawn(ModEntities.ABUBILLA, POS);
		a.empezarAccion(Abubilla.SONDEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Abubilla.SONDEAR, "termina sola");
			h.succeed();
		});
	}
}
