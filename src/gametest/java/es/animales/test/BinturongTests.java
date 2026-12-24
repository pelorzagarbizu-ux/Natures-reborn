package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Binturong;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BinturongTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Binturong a = h.spawn(ModEntities.BINTURONG, POS);
		a.fijarVariante(1);
		Binturong cria = (Binturong) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Binturong a = h.spawn(ModEntities.BINTURONG, POS);
		a.empezarAccion(Binturong.DEJAR_OLOR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Binturong.DEJAR_OLOR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 4000)
	public void seCuelgaDeLaCola(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 5, z), net.minecraft.world.level.block.Blocks.JUNGLE_LOG);
			}
		}
		Binturong b = h.spawn(ModEntities.BINTURONG, new BlockPos(3, 2, 3));
		b.impaciente();
		Corral.cerca(h, b, new BlockPos(3, 2, 3));
		h.succeedWhen(() -> h.assertTrue(b.colgado(), "colgado de la rama"));
	}

	@GameTest
	public void hueleAPalomitas(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Binturong b = h.spawnWithNoFreeWill(ModEntities.BINTURONG, POS);
		h.spawn(net.minecraft.world.entity.EntityTypes.CHICKEN, new BlockPos(4, 2, 4));
		h.assertTrue(b.perfumar(h.getLevel()) >= 1, "la gallina viene al olor");
		h.succeed();
	}
}
