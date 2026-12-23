package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Manul;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class ManulTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Manul a = h.spawn(ModEntities.MANUL, POS);
		a.fijarVariante(1);
		Manul cria = (Manul) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Manul a = h.spawn(ModEntities.MANUL, POS);
		a.empezarAccion(Manul.HACER_LA_HOGAZA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Manul.HACER_LA_HOGAZA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void seAplastaSiVeUnaFiera(final GameTestHelper h) {
		Manul m = h.spawn(ModEntities.MANUL, POS);
		h.spawnWithNoFreeWill(ModEntities.TIGRE, new BlockPos(6, 2, 6));
		h.succeedWhen(() -> h.assertTrue(m.escondido(), "se esconde"));
	}
}
