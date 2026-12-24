package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.MusaranaElefante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MusaranaElefanteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		MusaranaElefante a = h.spawn(ModEntities.MUSARANA_ELEFANTE, POS);
		a.fijarVariante(1);
		MusaranaElefante cria = (MusaranaElefante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		MusaranaElefante a = h.spawn(ModEntities.MUSARANA_ELEFANTE, POS);
		a.empezarAccion(MusaranaElefante.TAMBORILEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != MusaranaElefante.TAMBORILEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void correYPara(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		MusaranaElefante m = h.spawn(ModEntities.MUSARANA_ELEFANTE, new BlockPos(3, 2, 3));
		m.echarACorrer();
		h.assertTrue(m.corriendo(), "turbo");
		h.runAfterDelay(100, () -> {
			h.assertTrue(!m.corriendo(), "y descansa");
			h.succeed();
		});
	}
}
