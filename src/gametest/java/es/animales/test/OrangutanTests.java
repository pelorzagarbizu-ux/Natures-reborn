package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Orangutan;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OrangutanTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Orangutan a = h.spawn(ModEntities.ORANGUTAN, POS);
		a.fijarVariante(1);
		Orangutan cria = (Orangutan) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Orangutan a = h.spawn(ModEntities.ORANGUTAN, POS);
		a.empezarAccion(Orangutan.ESTIRAR_BRAZOS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Orangutan.ESTIRAR_BRAZOS, "termina sola");
			h.succeed();
		});
	}
}
