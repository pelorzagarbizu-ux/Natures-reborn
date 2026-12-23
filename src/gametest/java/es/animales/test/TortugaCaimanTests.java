package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.TortugaCaiman;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TortugaCaimanTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		TortugaCaiman a = h.spawn(ModEntities.TORTUGA_CAIMAN, POS);
		a.fijarVariante(1);
		TortugaCaiman cria = (TortugaCaiman) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		TortugaCaiman a = h.spawn(ModEntities.TORTUGA_CAIMAN, POS);
		a.empezarAccion(TortugaCaiman.BOSTEZAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != TortugaCaiman.BOSTEZAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 700)
	public void pescaConLaLengua(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				boolean borde = x == 0 || z == 0 || x == 6 || z == 6;
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
				for (int y = 2; y < 4; y++) {
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.GLASS : net.minecraft.world.level.block.Blocks.WATER);
				}
				h.setBlock(new BlockPos(x, 4, z), net.minecraft.world.level.block.Blocks.GLASS);
			}
		}
		TortugaCaiman t = h.spawn(ModEntities.TORTUGA_CAIMAN, new BlockPos(3, 2, 3));
		t.setTarget(null);
		t.saltarEspera();
		var pez = h.spawn(net.minecraft.world.entity.EntityTypes.COD, new BlockPos(2, 2, 2));
		h.succeedWhen(() -> h.assertTrue(!pez.isAlive(), "el pez ha picado"));
	}
}
