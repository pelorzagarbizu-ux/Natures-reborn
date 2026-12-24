package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Luciernaga;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LuciernagaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Luciernaga a = h.spawn(ModEntities.LUCIERNAGA, POS);
		a.fijarVariante(1);
		Luciernaga cria = (Luciernaga) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Luciernaga a = h.spawn(ModEntities.LUCIERNAGA, POS);
		a.empezarAccion(Luciernaga.LIMPIAR_ANTENA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Luciernaga.LIMPIAR_ANTENA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void seEnciendeEnLoOscuro(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 2; y < 6; y++) {
					if (x == 0 || z == 0 || x == 6 || z == 6 || y == 5) {
						h.setBlock(new BlockPos(x, y, z), net.minecraft.world.level.block.Blocks.STONE);
					}
				}
			}
		}
		Luciernaga a = h.spawn(ModEntities.LUCIERNAGA, new BlockPos(3, 2, 3));
		h.succeedWhen(() -> h.assertTrue(a.encendida(), "encendida"));
	}
}
