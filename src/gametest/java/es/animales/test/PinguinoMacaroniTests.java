package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.PinguinoMacaroni;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PinguinoMacaroniTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		PinguinoMacaroni a = h.spawn(ModEntities.PINGUINO_MACARONI, POS);
		a.fijarVariante(1);
		PinguinoMacaroni cria = (PinguinoMacaroni) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		PinguinoMacaroni a = h.spawn(ModEntities.PINGUINO_MACARONI, POS);
		a.empezarAccion(PinguinoMacaroni.AGITAR_PENACHOS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != PinguinoMacaroni.AGITAR_PENACHOS, "termina sola");
			h.succeed();
		});
	}
}
