package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.DikDik;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class DikDikTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		DikDik a = h.spawn(ModEntities.DIK_DIK, POS);
		a.fijarVariante(1);
		DikDik cria = (DikDik) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		DikDik a = h.spawn(ModEntities.DIK_DIK, POS);
		a.empezarAccion(DikDik.MARCAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != DikDik.MARCAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void siempreConSuPareja(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		var a = h.spawn(ModEntities.DIK_DIK, POS);
		var b = h.spawn(ModEntities.DIK_DIK, new BlockPos(4, 2, 4));
		h.runAfterDelay(60, () -> {
			h.assertTrue(a.pareja() == b && b.pareja() == a, "se han elegido");
			a.avisar(a.position());
			h.assertTrue(a.espantado() && b.espantado(), "huyen los dos");
			h.succeed();
		});
	}
}
