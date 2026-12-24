package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.PajaroCarpintero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PajaroCarpinteroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		PajaroCarpintero a = h.spawn(ModEntities.PAJARO_CARPINTERO, POS);
		a.fijarVariante(1);
		PajaroCarpintero cria = (PajaroCarpintero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		PajaroCarpintero a = h.spawn(ModEntities.PAJARO_CARPINTERO, POS);
		a.empezarAccion(PajaroCarpintero.CHILLAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != PajaroCarpintero.CHILLAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 4000)
	public void seAgarraAlTronco(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int y = 2; y < 7; y++) {
			h.setBlock(new BlockPos(3, y, 3), net.minecraft.world.level.block.Blocks.OAK_LOG);
		}
		PajaroCarpintero p = h.spawn(ModEntities.PAJARO_CARPINTERO, new BlockPos(1, 2, 1));
		p.impaciente();
		Corral.cerca(h, p, new BlockPos(1, 2, 1));
		h.succeedWhen(() -> h.assertTrue(p.agarrado(), "agarrado al tronco"));
	}
}
