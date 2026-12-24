package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Gavial;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GavialTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Gavial a = h.spawn(ModEntities.GAVIAL, POS);
		a.fijarVariante(1);
		Gavial cria = (Gavial) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Gavial a = h.spawn(ModEntities.GAVIAL, POS);
		a.empezarAccion(Gavial.ZUMBAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Gavial.ZUMBAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 600)
	public void soloQuierePeces(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		Gavial g = h.spawn(ModEntities.GAVIAL, new BlockPos(3, 3, 3));
		var pez = h.spawn(net.minecraft.world.entity.EntityTypes.COD, new BlockPos(5, 3, 5));
		h.onEachTick(g::hambriento);
		h.succeedWhen(() -> h.assertTrue(g.getTarget() == pez || !pez.isAlive(), "a por el pez"));
	}
}
