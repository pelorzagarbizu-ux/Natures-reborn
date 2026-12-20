package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.TopoNarizEstrellada;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TopoNarizEstrelladaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		TopoNarizEstrellada a = h.spawn(ModEntities.TOPO_NARIZ_ESTRELLADA, POS);
		a.fijarVariante(1);
		TopoNarizEstrellada cria = (TopoNarizEstrellada) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		TopoNarizEstrellada a = h.spawn(ModEntities.TOPO_NARIZ_ESTRELLADA, POS);
		a.empezarAccion(TopoNarizEstrellada.ESCUCHAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != TopoNarizEstrellada.ESCUCHAR, "termina sola");
			h.succeed();
		});
	}
}
