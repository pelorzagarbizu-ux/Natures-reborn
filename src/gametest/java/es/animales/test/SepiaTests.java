package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Sepia;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SepiaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Sepia a = h.spawn(ModEntities.SEPIA, POS);
		a.fijarVariante(1);
		Sepia cria = (Sepia) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Sepia a = h.spawn(ModEntities.SEPIA, POS);
		a.empezarAccion(Sepia.HIPNOTIZAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Sepia.HIPNOTIZAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void sueltaTinta(final GameTestHelper h) {
		Sepia s = h.spawnWithNoFreeWill(ModEntities.SEPIA, POS);
		s.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F);
		h.assertTrue(s.conTinta(), "nube de tinta");
		h.succeed();
	}
}
