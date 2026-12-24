package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Cachalote;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CachaloteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Cachalote a = h.spawn(ModEntities.CACHALOTE, POS);
		a.fijarVariante(1);
		Cachalote cria = (Cachalote) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Cachalote a = h.spawn(ModEntities.CACHALOTE, POS);
		a.empezarAccion(Cachalote.MECERSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Cachalote.MECERSE, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 100)
	public void seDespiertaSiLeDan(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		Cachalote a = h.spawn(ModEntities.CACHALOTE, new BlockPos(3, 3, 3));
		a.dormir(400);
		h.runAfterDelay(20, () -> {
			h.assertTrue(a.dormido() && a.getXRot() == 0, "duerme de pie");
			a.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1.0F);
			h.assertTrue(!a.dormido(), "despierto");
			h.succeed();
		});
	}
}
