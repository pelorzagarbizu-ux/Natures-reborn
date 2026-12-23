package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CaballitoMar;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CaballitoMarTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CaballitoMar a = h.spawn(ModEntities.CABALLITO_MAR, POS);
		a.fijarVariante(1);
		CaballitoMar cria = (CaballitoMar) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CaballitoMar a = h.spawn(ModEntities.CABALLITO_MAR, POS);
		a.empezarAccion(CaballitoMar.SALUDAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CaballitoMar.SALUDAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 900)
	public void seAgarraAlAlga(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		for (int x = 1; x < 6; x += 2) {
			for (int z = 1; z < 6; z += 2) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.SAND);
				h.setBlock(new BlockPos(x, 2, z), net.minecraft.world.level.block.Blocks.SEAGRASS);
			}
		}
		CaballitoMar c = h.spawn(ModEntities.CABALLITO_MAR, new BlockPos(3, 4, 3));
		h.onEachTick(c::impaciente);
		h.succeedWhen(() -> h.assertTrue(c.amarrado(), "bien agarrado"));
	}
}
