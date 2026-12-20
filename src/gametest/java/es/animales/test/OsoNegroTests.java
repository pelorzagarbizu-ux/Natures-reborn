package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.OsoNegro;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OsoNegroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		OsoNegro a = h.spawn(ModEntities.OSO_NEGRO, POS);
		a.fijarVariante(1);
		OsoNegro cria = (OsoNegro) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		OsoNegro a = h.spawn(ModEntities.OSO_NEGRO, POS);
		a.empezarAccion(OsoNegro.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != OsoNegro.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
