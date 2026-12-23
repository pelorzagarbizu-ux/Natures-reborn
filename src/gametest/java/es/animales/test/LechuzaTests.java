package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Lechuza;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LechuzaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Lechuza a = h.spawn(ModEntities.LECHUZA, POS);
		a.fijarVariante(1);
		Lechuza cria = (Lechuza) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Lechuza a = h.spawn(ModEntities.LECHUZA, POS);
		a.empezarAccion(Lechuza.GIRAR_CABEZA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Lechuza.GIRAR_CABEZA, "termina sola");
			h.succeed();
		});
	}
}
