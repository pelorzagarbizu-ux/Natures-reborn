package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MurcielagoOrejudo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MurcielagoOrejudoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MurcielagoOrejudo a = h.spawn(ModEntities.MURCIELAGO_OREJUDO, POS);
		a.fijarVariante(1);
		MurcielagoOrejudo cria = (MurcielagoOrejudo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MurcielagoOrejudo a = h.spawn(ModEntities.MURCIELAGO_OREJUDO, POS);
		a.empezarAccion(MurcielagoOrejudo.CHILLAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MurcielagoOrejudo.CHILLAR, "termina sola");
			h.succeed();
		});
	}
}
