package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.PerroSalvaje;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PerroSalvajeTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		PerroSalvaje a = h.spawn(ModEntities.PERRO_SALVAJE, POS);
		a.fijarVariante(1);
		PerroSalvaje cria = (PerroSalvaje) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		PerroSalvaje a = h.spawn(ModEntities.PERRO_SALVAJE, POS);
		a.empezarAccion(PerroSalvaje.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != PerroSalvaje.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
