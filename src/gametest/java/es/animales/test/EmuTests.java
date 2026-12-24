package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Emu;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class EmuTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Emu a = h.spawn(ModEntities.EMU, POS);
		a.fijarVariante(1);
		Emu cria = (Emu) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Emu a = h.spawn(ModEntities.EMU, POS);
		a.empezarAccion(Emu.CURIOSEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Emu.CURIOSEAR, "termina sola");
			h.succeed();
		});
	}
}
