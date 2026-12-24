package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Fosa;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class FosaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Fosa a = h.spawn(ModEntities.FOSA, POS);
		a.fijarVariante(1);
		Fosa cria = (Fosa) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Fosa a = h.spawn(ModEntities.FOSA, POS);
		a.empezarAccion(Fosa.OTEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Fosa.OTEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 4000)
	public void subeYBajaCabezaAbajo(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int y = 2; y < 7; y++) {
			h.setBlock(new BlockPos(3, y, 3), net.minecraft.world.level.block.Blocks.OAK_LOG);
		}
		Fosa p = h.spawn(ModEntities.FOSA, new BlockPos(1, 2, 1));
		p.impaciente();
		Corral.cerca(h, p, new BlockPos(1, 2, 1));
		h.succeedWhen(() -> h.assertTrue(p.agarrado() && p.bajando(), "agarrado al tronco"));
	}

	@GameTest(maxTicks = 500)
	public void cazaRatas(final GameTestHelper h) {
		Fosa f = h.spawn(ModEntities.FOSA, POS);
		f.hambriento();
		h.onEachTick(f::hambriento);
		var presa = h.spawnWithNoFreeWill(ModEntities.RATA_MONTE, new BlockPos(4, 2, 4));
		h.succeedWhen(() -> h.assertTrue(!presa.isAlive(), "la rata ha caído"));
	}
}
