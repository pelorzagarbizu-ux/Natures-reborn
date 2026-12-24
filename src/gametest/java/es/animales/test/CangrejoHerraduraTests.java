package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CangrejoHerradura;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CangrejoHerraduraTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CangrejoHerradura a = h.spawn(ModEntities.CANGREJO_HERRADURA, POS);
		a.fijarVariante(1);
		CangrejoHerradura cria = (CangrejoHerradura) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CangrejoHerradura a = h.spawn(ModEntities.CANGREJO_HERRADURA, POS);
		a.empezarAccion(CangrejoHerradura.ESCARBAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CangrejoHerradura.ESCARBAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void seEnderezaSolo(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		CangrejoHerradura a = h.spawn(ModEntities.CANGREJO_HERRADURA, new BlockPos(3, 2, 3));
		a.volcar(90);
		h.runAfterDelay(30, () -> h.assertTrue(a.volcado() && a.isImmobile(), "patas arriba"));
		h.runAfterDelay(110, () -> {
			h.assertTrue(!a.volcado(), "del derecho");
			h.succeed();
		});
	}
}
