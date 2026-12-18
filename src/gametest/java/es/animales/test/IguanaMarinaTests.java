package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.IguanaMarina;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class IguanaMarinaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		IguanaMarina a = h.spawn(ModEntities.IGUANA_MARINA, POS);
		a.fijarVariante(1);
		IguanaMarina cria = (IguanaMarina) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		IguanaMarina a = h.spawn(ModEntities.IGUANA_MARINA, POS);
		a.empezarAccion(IguanaMarina.ESTIRAR_COLA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != IguanaMarina.ESTIRAR_COLA, "termina sola");
			h.succeed();
		});
	}
}
