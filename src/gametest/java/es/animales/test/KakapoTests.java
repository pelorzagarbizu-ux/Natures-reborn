package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Kakapo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class KakapoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Kakapo a = h.spawn(ModEntities.KAKAPO, POS);
		a.fijarVariante(1);
		Kakapo cria = (Kakapo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Kakapo a = h.spawn(ModEntities.KAKAPO, POS);
		a.empezarAccion(Kakapo.ROER_RAICES, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Kakapo.ROER_RAICES, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void elBumLlamaALosDemas(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Kakapo a = h.spawnWithNoFreeWill(ModEntities.KAKAPO, POS);
		h.spawn(ModEntities.KAKAPO, new BlockPos(5, 2, 5));
		h.assertTrue(a.bum(h.getLevel()) >= 1, "el otro viene a ver");
		h.succeed();
	}
}
