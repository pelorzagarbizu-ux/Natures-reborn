package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Jerbo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class JerboTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Jerbo a = h.spawn(ModEntities.JERBO, POS);
		a.fijarVariante(1);
		Jerbo cria = (Jerbo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Jerbo a = h.spawn(ModEntities.JERBO, POS);
		a.empezarAccion(Jerbo.GIRAR_OREJAS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Jerbo.GIRAR_OREJAS, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void siempreEncuentraAlgo(final GameTestHelper h) {
		Jerbo j = h.spawnWithNoFreeWill(ModEntities.JERBO, POS);
		for (int i = 0; i < 50; i++) {
			h.assertTrue(!j.hallazgo().isEmpty(), "algo sale de la arena");
		}
		h.succeed();
	}
}
