package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Orca;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OrcaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Orca a = h.spawn(ModEntities.ORCA, POS);
		a.fijarVariante(1);
		Orca cria = (Orca) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Orca a = h.spawn(ModEntities.ORCA, POS);
		a.empezarAccion(Orca.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Orca.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
