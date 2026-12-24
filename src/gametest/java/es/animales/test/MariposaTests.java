package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Mariposa;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MariposaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Mariposa a = h.spawn(ModEntities.MARIPOSA, POS);
		a.fijarVariante(1);
		Mariposa cria = (Mariposa) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Mariposa a = h.spawn(ModEntities.MARIPOSA, POS);
		a.empezarAccion(Mariposa.LUCIR_ALAS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Mariposa.LUCIR_ALAS, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 4000)
	public void sePosaEnLasFlores(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.GRASS_BLOCK);
			}
		}
		for (int k = 0; k < 7; k += 2) {
			h.setBlock(new BlockPos(k, 2, 3), net.minecraft.world.level.block.Blocks.POPPY);
			h.setBlock(new BlockPos(3, 2, k), net.minecraft.world.level.block.Blocks.DANDELION);
		}
		Mariposa m = h.spawn(ModEntities.MARIPOSA, new BlockPos(1, 3, 1));
		m.impaciente();
		Corral.cerca(h, m, new BlockPos(1, 3, 1));
		h.succeedWhen(() -> h.assertTrue(m.posado(), "posada en una flor"));
	}
}
