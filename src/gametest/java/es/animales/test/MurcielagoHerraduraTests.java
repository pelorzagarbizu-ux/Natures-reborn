package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MurcielagoHerradura;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MurcielagoHerraduraTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MurcielagoHerradura a = h.spawn(ModEntities.MURCIELAGO_HERRADURA, POS);
		a.fijarVariante(1);
		MurcielagoHerradura cria = (MurcielagoHerradura) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MurcielagoHerradura a = h.spawn(ModEntities.MURCIELAGO_HERRADURA, POS);
		a.empezarAccion(MurcielagoHerradura.CHILLAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MurcielagoHerradura.CHILLAR, "termina sola");
			h.succeed();
		});
	}
}
