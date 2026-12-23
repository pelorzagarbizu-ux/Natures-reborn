package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Babirusa;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BabirusaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Babirusa a = h.spawn(ModEntities.BABIRUSA, POS);
		a.fijarVariante(1);
		Babirusa cria = (Babirusa) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Babirusa a = h.spawn(ModEntities.BABIRUSA, POS);
		a.empezarAccion(Babirusa.HUSMEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Babirusa.HUSMEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void elBoxeoEmpiezaYAcaba(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Babirusa a = h.spawn(ModEntities.BABIRUSA, new BlockPos(2, 2, 3)), b = h.spawn(ModEntities.BABIRUSA, new BlockPos(4, 2, 3));
		a.retar(b);
		h.assertTrue(a.boxeando() && b.boxeando(), "los dos se plantan");
		h.runAfterDelay(160, () -> {
			h.assertTrue(!a.boxeando() && !b.boxeando() && a.isAlive() && b.isAlive(), "y nadie sale herido");
			h.succeed();
		});
	}
}
