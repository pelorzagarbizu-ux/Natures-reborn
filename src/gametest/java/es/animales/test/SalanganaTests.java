package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Salangana;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SalanganaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Salangana a = h.spawn(ModEntities.SALANGANA, POS);
		a.fijarVariante(1);
		Salangana cria = (Salangana) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Salangana a = h.spawn(ModEntities.SALANGANA, POS);
		a.empezarAccion(Salangana.ENCOGERSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Salangana.ENCOGERSE, "termina sola");
			h.succeed();
		});
	}
}
