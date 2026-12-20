package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Suricata;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SuricataTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Suricata a = h.spawn(ModEntities.SURICATA, POS);
		a.fijarVariante(1);
		Suricata cria = (Suricata) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Suricata a = h.spawn(ModEntities.SURICATA, POS);
		a.empezarAccion(Suricata.ASOLEARSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Suricata.ASOLEARSE, "termina sola");
			h.succeed();
		});
	}
}
