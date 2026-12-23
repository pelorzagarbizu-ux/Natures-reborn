package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Libelula;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LibelulaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Libelula a = h.spawn(ModEntities.LIBELULA, POS);
		a.fijarVariante(1);
		Libelula cria = (Libelula) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Libelula a = h.spawn(ModEntities.LIBELULA, POS);
		a.empezarAccion(Libelula.GIRAR_CABEZA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Libelula.GIRAR_CABEZA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void vuelaSinCaerse(final GameTestHelper h) {
		Libelula l = h.spawn(ModEntities.LIBELULA, new BlockPos(3, 4, 3));
		h.runAfterDelay(200, () -> {
			h.assertTrue(l.isAlive() && l.getHealth() == l.getMaxHealth(), "sigue entera");
			h.succeed();
		});
	}
}
