package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Perezoso;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PerezosoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Perezoso a = h.spawn(ModEntities.PEREZOSO, POS);
		a.fijarVariante(1);
		Perezoso cria = (Perezoso) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Perezoso a = h.spawn(ModEntities.PEREZOSO, POS);
		a.empezarAccion(Perezoso.SACUDIR_CABEZA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Perezoso.SACUDIR_CABEZA, "termina sola");
			h.succeed();
		});
	}
}
