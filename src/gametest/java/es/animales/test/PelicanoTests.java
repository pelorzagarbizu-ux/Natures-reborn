package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Pelicano;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PelicanoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Pelicano a = h.spawn(ModEntities.PELICANO, POS);
		a.fijarVariante(1);
		Pelicano cria = (Pelicano) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Pelicano a = h.spawn(ModEntities.PELICANO, POS);
		a.empezarAccion(Pelicano.RASCARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Pelicano.RASCARSE, "termina sola");
			h.succeed();
		});
	}
}
