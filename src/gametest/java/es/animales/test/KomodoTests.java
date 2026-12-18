package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Komodo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class KomodoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Komodo a = h.spawn(ModEntities.KOMODO, POS);
		a.fijarVariante(1);
		Komodo cria = (Komodo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Komodo a = h.spawn(ModEntities.KOMODO, POS);
		a.empezarAccion(Komodo.BARRER_COLA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Komodo.BARRER_COLA, "termina sola");
			h.succeed();
		});
	}
}
