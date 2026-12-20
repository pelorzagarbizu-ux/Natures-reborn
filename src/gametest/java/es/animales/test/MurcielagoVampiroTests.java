package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MurcielagoVampiro;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MurcielagoVampiroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MurcielagoVampiro a = h.spawn(ModEntities.MURCIELAGO_VAMPIRO, POS);
		a.fijarVariante(1);
		MurcielagoVampiro cria = (MurcielagoVampiro) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MurcielagoVampiro a = h.spawn(ModEntities.MURCIELAGO_VAMPIRO, POS);
		a.empezarAccion(MurcielagoVampiro.CHILLAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MurcielagoVampiro.CHILLAR, "termina sola");
			h.succeed();
		});
	}
}
