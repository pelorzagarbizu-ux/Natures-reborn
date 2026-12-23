package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CangrejoErmitano;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CangrejoErmitanoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CangrejoErmitano a = h.spawn(ModEntities.CANGREJO_ERMITANO, POS);
		a.fijarVariante(1);
		CangrejoErmitano cria = (CangrejoErmitano) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CangrejoErmitano a = h.spawn(ModEntities.CANGREJO_ERMITANO, POS);
		a.empezarAccion(CangrejoErmitano.SALUDAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CangrejoErmitano.SALUDAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 100)
	public void cambiaDeConcha(final GameTestHelper h) {
		CangrejoErmitano c = h.spawn(ModEntities.CANGREJO_ERMITANO, POS);
		c.fijarVariante(0);
		c.mudarse(2);
		h.succeedWhen(() -> h.assertValueEqual(2, c.variante(), "concha nueva"));
	}

	@GameTest(maxTicks = 200)
	public void seEscondeConUnGolpe(final GameTestHelper h) {
		CangrejoErmitano c = h.spawn(ModEntities.CANGREJO_ERMITANO, POS);
		c.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F);
		h.assertTrue(c.escondido(), "se mete en casa");
		h.succeedWhen(() -> h.assertTrue(!c.escondido(), "y vuelve a salir"));
	}
}
