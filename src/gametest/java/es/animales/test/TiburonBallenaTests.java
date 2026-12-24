package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.TiburonBallena;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TiburonBallenaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		TiburonBallena a = h.spawn(ModEntities.TIBURON_BALLENA, POS);
		a.fijarVariante(1);
		TiburonBallena cria = (TiburonBallena) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		TiburonBallena a = h.spawn(ModEntities.TIBURON_BALLENA, POS);
		a.empezarAccion(TiburonBallena.BOCANADA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != TiburonBallena.BOCANADA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 100)
	public void lleveSequito(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		TiburonBallena a = h.spawn(ModEntities.TIBURON_BALLENA, new BlockPos(3, 3, 3));
		h.spawn(net.minecraft.world.entity.EntityTypes.COD, new BlockPos(5, 3, 5));
		h.spawn(net.minecraft.world.entity.EntityTypes.COD, new BlockPos(1, 3, 5));
		h.runAfterDelay(5, () -> {
			h.assertTrue(a.sequito(h.getLevel()) >= 2, "los peces van con él");
			h.succeed();
		});
	}
}
