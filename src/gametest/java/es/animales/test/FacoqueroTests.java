package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Facoquero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class FacoqueroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Facoquero a = h.spawn(ModEntities.FACOQUERO, POS);
		a.fijarVariante(1);
		Facoquero cria = (Facoquero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Facoquero a = h.spawn(ModEntities.FACOQUERO, POS);
		a.empezarAccion(Facoquero.COMER_DE_RODILLAS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Facoquero.COMER_DE_RODILLAS, "termina sola");
			h.succeed();
		});
	}
}
