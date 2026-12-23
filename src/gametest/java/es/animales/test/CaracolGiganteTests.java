package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CaracolGigante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CaracolGiganteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CaracolGigante a = h.spawn(ModEntities.CARACOL_GIGANTE, POS);
		a.fijarVariante(1);
		CaracolGigante cria = (CaracolGigante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CaracolGigante a = h.spawn(ModEntities.CARACOL_GIGANTE, POS);
		a.empezarAccion(CaracolGigante.RASPAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CaracolGigante.RASPAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void seEscondeYVuelveASalir(final GameTestHelper h) {
		CaracolGigante c = h.spawn(ModEntities.CARACOL_GIGANTE, POS);
		c.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F);
		h.assertTrue(c.escondido(), "se mete en la concha");
		h.runAfterDelay(200, () -> {
			h.assertTrue(!c.escondido(), "y vuelve a salir");
			h.succeed();
		});
	}
}
