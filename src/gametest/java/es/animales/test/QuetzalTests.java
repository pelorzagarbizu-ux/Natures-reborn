package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Quetzal;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class QuetzalTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Quetzal a = h.spawn(ModEntities.QUETZAL, POS);
		a.fijarVariante(1);
		Quetzal cria = (Quetzal) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Quetzal a = h.spawn(ModEntities.QUETZAL, POS);
		a.empezarAccion(Quetzal.LUCIR_COLA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Quetzal.LUCIR_COLA, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void plantaArboles(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.GRASS_BLOCK);
			}
		}
		Quetzal q = h.spawnWithNoFreeWill(ModEntities.QUETZAL, new BlockPos(3, 2, 3));
		h.assertTrue(q.sembrar(h.getLevel()), "la semilla prende");
		h.assertBlockPresent(net.minecraft.world.level.block.Blocks.JUNGLE_SAPLING, new BlockPos(3, 2, 3));
		h.succeed();
	}
}
