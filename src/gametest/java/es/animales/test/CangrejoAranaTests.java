package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CangrejoArana;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CangrejoAranaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CangrejoArana a = h.spawn(ModEntities.CANGREJO_ARANA, POS);
		a.fijarVariante(1);
		CangrejoArana cria = (CangrejoArana) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CangrejoArana a = h.spawn(ModEntities.CANGREJO_ARANA, POS);
		a.empezarAccion(CangrejoArana.PICOTEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CangrejoArana.PICOTEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void barreElFondo(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		CangrejoArana a = h.spawn(ModEntities.CANGREJO_ARANA, new BlockPos(3, 2, 3));
		var resto = h.spawnItem(net.minecraft.world.item.Items.COD, new BlockPos(5, 3, 5));
		h.onEachTick(() -> {
			if (h.getTick() % 40 == 0) {
				a.impaciente();
			}
		});
		h.succeedWhen(() -> h.assertTrue(!resto.isAlive(), "todo limpio"));
	}
}
