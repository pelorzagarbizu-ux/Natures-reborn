package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MurcielagoPescador;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MurcielagoPescadorTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MurcielagoPescador a = h.spawn(ModEntities.MURCIELAGO_PESCADOR, POS);
		a.fijarVariante(1);
		MurcielagoPescador cria = (MurcielagoPescador) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MurcielagoPescador a = h.spawn(ModEntities.MURCIELAGO_PESCADOR, POS);
		a.empezarAccion(MurcielagoPescador.CHILLAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MurcielagoPescador.CHILLAR, "termina sola");
			h.succeed();
		});
	}
}
