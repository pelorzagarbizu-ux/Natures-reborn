package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Serpiente;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SerpienteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Serpiente a = h.spawn(ModEntities.SERPIENTE, POS);
		a.fijarVariante(1);
		Serpiente cria = (Serpiente) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Serpiente a = h.spawn(ModEntities.SERPIENTE, POS);
		a.empezarAccion(Serpiente.ONDULAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Serpiente.ONDULAR, "termina sola");
			h.succeed();
		});
	}
}
