package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Tuatara;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TuataraTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Tuatara a = h.spawn(ModEntities.TUATARA, POS);
		a.fijarVariante(1);
		Tuatara cria = (Tuatara) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Tuatara a = h.spawn(ModEntities.TUATARA, POS);
		a.empezarAccion(Tuatara.OTEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Tuatara.OTEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1600)
	public void cazaBichos(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Tuatara a = h.spawn(ModEntities.TUATARA, new BlockPos(2, 2, 2));
		var g = h.spawnWithNoFreeWill(ModEntities.GRILLO_CUEVA, new BlockPos(4, 2, 4));
		h.onEachTick(a::hambriento);
		Corral.cerca(h, a, new BlockPos(3, 2, 3));
		h.succeedWhen(() -> h.assertTrue(!g.isAlive(), "cenado"));
	}
}
