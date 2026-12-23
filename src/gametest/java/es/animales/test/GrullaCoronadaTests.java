package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.GrullaCoronada;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GrullaCoronadaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		GrullaCoronada a = h.spawn(ModEntities.GRULLA_CORONADA, POS);
		a.fijarVariante(1);
		GrullaCoronada cria = (GrullaCoronada) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		GrullaCoronada a = h.spawn(ModEntities.GRULLA_CORONADA, POS);
		a.empezarAccion(GrullaCoronada.PICOTEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != GrullaCoronada.PICOTEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void bailanEnPareja(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		GrullaCoronada a = h.spawn(ModEntities.GRULLA_CORONADA, new BlockPos(2, 2, 3)), b = h.spawn(ModEntities.GRULLA_CORONADA, new BlockPos(4, 2, 3));
		h.runAfterDelay(5, () -> {
			a.bailar(b);
			b.bailar(a);
			h.assertTrue(a.bailando() && b.bailando(), "a bailar");
		});
		h.runAfterDelay(200, () -> {
			h.assertTrue(!a.bailando() && !b.bailando(), "se acaba el baile");
			h.succeed();
		});
	}
}
