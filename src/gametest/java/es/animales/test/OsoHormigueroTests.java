package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.OsoHormiguero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OsoHormigueroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		OsoHormiguero a = h.spawn(ModEntities.OSO_HORMIGUERO, POS);
		a.fijarVariante(1);
		OsoHormiguero cria = (OsoHormiguero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		OsoHormiguero a = h.spawn(ModEntities.OSO_HORMIGUERO, POS);
		a.empezarAccion(OsoHormiguero.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != OsoHormiguero.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
