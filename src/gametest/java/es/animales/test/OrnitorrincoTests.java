package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Ornitorrinco;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OrnitorrincoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Ornitorrinco a = h.spawn(ModEntities.ORNITORRINCO, POS);
		a.fijarVariante(1);
		Ornitorrinco cria = (Ornitorrinco) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Ornitorrinco a = h.spawn(ModEntities.ORNITORRINCO, POS);
		a.empezarAccion(Ornitorrinco.SACUDIRSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Ornitorrinco.SACUDIRSE, "termina sola");
			h.succeed();
		});
	}
}
