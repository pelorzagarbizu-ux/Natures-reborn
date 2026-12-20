package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Cisne;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CisneTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Cisne a = h.spawn(ModEntities.CISNE, POS);
		a.fijarVariante(1);
		Cisne cria = (Cisne) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Cisne a = h.spawn(ModEntities.CISNE, POS);
		a.empezarAccion(Cisne.MIRAR_AL_LADO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Cisne.MIRAR_AL_LADO, "termina sola");
			h.succeed();
		});
	}
}
