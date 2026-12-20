package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Chimpance;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class ChimpanceTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Chimpance a = h.spawn(ModEntities.CHIMPANCE, POS);
		a.fijarVariante(1);
		Chimpance cria = (Chimpance) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Chimpance a = h.spawn(ModEntities.CHIMPANCE, POS);
		a.empezarAccion(Chimpance.BALANCEARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Chimpance.BALANCEARSE, "termina sola");
			h.succeed();
		});
	}
}
