package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.AguilaArpia;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class AguilaArpiaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		AguilaArpia a = h.spawn(ModEntities.AGUILA_ARPIA, POS);
		a.fijarVariante(1);
		AguilaArpia cria = (AguilaArpia) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		AguilaArpia a = h.spawn(ModEntities.AGUILA_ARPIA, POS);
		a.empezarAccion(AguilaArpia.LUCIR_PENACHO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != AguilaArpia.LUCIR_PENACHO, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void vaAPorElMono(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		AguilaArpia a = h.spawn(ModEntities.AGUILA_ARPIA, POS);
		var mono = h.spawnWithNoFreeWill(ModEntities.TITI_EMPERADOR, new BlockPos(5, 2, 5));
		a.hambrienta();
		Corral.cerca(h, a, POS);
		h.succeedWhen(() -> h.assertTrue(a.getTarget() == mono || !mono.isAlive(), "ya lo ha visto"));
	}
}
