package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Calao;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CalaoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Calao a = h.spawn(ModEntities.CALAO, POS);
		a.fijarVariante(1);
		Calao cria = (Calao) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Calao a = h.spawn(ModEntities.CALAO, POS);
		a.empezarAccion(Calao.LANZAR_FRUTA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Calao.LANZAR_FRUTA, "termina sola");
			h.succeed();
		});
	}
}
