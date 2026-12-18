package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Pulpo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PulpoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Pulpo a = h.spawn(ModEntities.PULPO, POS);
		a.fijarVariante(1);
		Pulpo cria = (Pulpo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Pulpo a = h.spawn(ModEntities.PULPO, POS);
		a.empezarAccion(Pulpo.MIRAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Pulpo.MIRAR, "termina sola");
			h.succeed();
		});
	}
}
