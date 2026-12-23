package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Beluga;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BelugaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Beluga a = h.spawn(ModEntities.BELUGA, POS);
		a.fijarVariante(1);
		Beluga cria = (Beluga) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Beluga a = h.spawn(ModEntities.BELUGA, POS);
		a.empezarAccion(Beluga.CANTAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Beluga.CANTAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void soplaAnillos(final GameTestHelper h) {
		Beluga b = h.spawnWithNoFreeWill(ModEntities.BELUGA, POS);
		b.soplarAnillo(h.getLevel());
		h.succeed();
	}
}
