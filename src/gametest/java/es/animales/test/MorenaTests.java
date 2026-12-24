package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Morena;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MorenaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Morena a = h.spawn(ModEntities.MORENA, POS);
		a.fijarVariante(1);
		Morena cria = (Morena) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Morena a = h.spawn(ModEntities.MORENA, POS);
		a.empezarAccion(Morena.BOSTEZAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Morena.BOSTEZAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void seMeteEnSuAgujero(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		for (int z = 0; z < 7; z++) {
			for (int y = 1; y < 6; y++) {
				h.setBlock(new BlockPos(1, y, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Morena a = h.spawn(ModEntities.MORENA, new BlockPos(4, 3, 3));
		h.onEachTick(() -> {
			if (!a.asomada() && h.getTick() % 60 == 0) {
				a.impaciente();
			}
		});
		h.succeedWhen(() -> h.assertTrue(a.asomada(), "asomada"));
	}
}
