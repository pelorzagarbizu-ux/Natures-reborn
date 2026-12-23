package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.ElefanteMarino;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class ElefanteMarinoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		ElefanteMarino a = h.spawn(ModEntities.ELEFANTE_MARINO, POS);
		a.fijarVariante(1);
		ElefanteMarino cria = (ElefanteMarino) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		ElefanteMarino a = h.spawn(ModEntities.ELEFANTE_MARINO, POS);
		a.empezarAccion(ElefanteMarino.BRAMAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != ElefanteMarino.BRAMAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void elDueloEmpiezaYAcaba(final GameTestHelper h) {
		ElefanteMarino a = h.spawn(ModEntities.ELEFANTE_MARINO, new BlockPos(1, 2, 1)), b = h.spawn(ModEntities.ELEFANTE_MARINO, new BlockPos(5, 2, 5));
		a.retar(b);
		h.assertTrue(a.enDuelo() && b.enDuelo(), "los dos se plantan");
		h.runAfterDelay(150, () -> {
			h.assertTrue(!a.enDuelo() && !b.enDuelo() && a.isAlive() && b.isAlive(), "y nadie sale herido");
			h.succeed();
		});
	}
}
