package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.GambaMantis;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GambaMantisTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		GambaMantis a = h.spawn(ModEntities.GAMBA_MANTIS, POS);
		a.fijarVariante(1);
		GambaMantis cria = (GambaMantis) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		GambaMantis a = h.spawn(ModEntities.GAMBA_MANTIS, POS);
		a.empezarAccion(GambaMantis.BOXEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != GambaMantis.BOXEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void rompeConchas(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		GambaMantis a = h.spawn(ModEntities.GAMBA_MANTIS, new BlockPos(2, 2, 2));
		var c = h.spawnWithNoFreeWill(ModEntities.BOGAVANTE, new BlockPos(4, 2, 4));
		h.onEachTick(a::hambrienta);
		h.succeedWhen(() -> h.assertTrue(!c.isAlive() || c.getAttributeBaseValue(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR) == 0, "concha rota"));
	}
}
