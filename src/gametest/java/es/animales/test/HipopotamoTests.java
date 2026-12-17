package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Hipopotamo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class HipopotamoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Hipopotamo a = h.spawn(ModEntities.HIPOPOTAMO, POS);
		a.fijarVariante(2);
		Hipopotamo cria = (Hipopotamo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Hipopotamo a = h.spawn(ModEntities.HIPOPOTAMO, POS);
		a.empezarAccion(Hipopotamo.COLA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Hipopotamo.COLA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 40)
	public void elPigmeoEsMasPequeno(final GameTestHelper h) {
		Hipopotamo a = h.spawn(ModEntities.HIPOPOTAMO, POS);
		a.fijarVariante(Hipopotamo.PIGMEO);
		h.runAfterDelay(5, () -> {
			h.assertTrue(a.getScale() < 0.7F, "más pequeño");
			h.succeed();
		});
	}
}
