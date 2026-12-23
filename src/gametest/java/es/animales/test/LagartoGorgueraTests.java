package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.LagartoGorguera;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LagartoGorgueraTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		LagartoGorguera a = h.spawn(ModEntities.LAGARTO_GORGUERA, POS);
		a.fijarVariante(1);
		LagartoGorguera cria = (LagartoGorguera) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		LagartoGorguera a = h.spawn(ModEntities.LAGARTO_GORGUERA, POS);
		a.empezarAccion(LagartoGorguera.VENTILAR_GORGUERA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != LagartoGorguera.VENTILAR_GORGUERA, "termina sola");
			h.succeed();
		});
	}
}
