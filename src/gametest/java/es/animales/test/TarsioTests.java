package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Tarsio;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TarsioTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Tarsio a = h.spawn(ModEntities.TARSIO, POS);
		a.fijarVariante(1);
		Tarsio cria = (Tarsio) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Tarsio a = h.spawn(ModEntities.TARSIO, POS);
		a.empezarAccion(Tarsio.GIRAR_CABEZA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Tarsio.GIRAR_CABEZA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 900)
	public void seAgarraAlTronco(final GameTestHelper h) {
		for (int y = 1; y < 7; y++) {
			h.setBlock(new BlockPos(3, y, 3), net.minecraft.world.level.block.Blocks.JUNGLE_LOG);
		}
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Tarsio t = h.spawn(ModEntities.TARSIO, new BlockPos(1, 2, 1));
		t.goalSelector.addGoal(0, new es.animales.entity.ai.TroncoGoal(t, 3, 1, 0));
		h.succeedWhen(() -> h.assertTrue(t.agarrado() && t.getY() > h.absolutePos(new BlockPos(3, 3, 3)).getY() + 0.5, "sube por el tronco"));
	}
}
