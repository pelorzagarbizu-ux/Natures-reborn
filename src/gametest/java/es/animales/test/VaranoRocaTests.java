package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.VaranoRoca;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class VaranoRocaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		VaranoRoca a = h.spawn(ModEntities.VARANO_ROCA, POS);
		a.fijarVariante(1);
		VaranoRoca cria = (VaranoRoca) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		VaranoRoca a = h.spawn(ModEntities.VARANO_ROCA, POS);
		a.empezarAccion(VaranoRoca.DESCANSAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != VaranoRoca.DESCANSAR, "termina sola");
			h.succeed();
		});
	}
}
