package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Mapache;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MapacheTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Mapache a = h.spawn(ModEntities.MAPACHE, POS);
		a.fijarVariante(1);
		Mapache cria = (Mapache) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Mapache a = h.spawn(ModEntities.MAPACHE, POS);
		a.empezarAccion(Mapache.ESTIRARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Mapache.ESTIRARSE, "termina sola");
			h.succeed();
		});
	}
}
