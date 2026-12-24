package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.TitiEmperador;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TitiEmperadorTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		TitiEmperador a = h.spawn(ModEntities.TITI_EMPERADOR, POS);
		a.fijarVariante(1);
		TitiEmperador cria = (TitiEmperador) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		TitiEmperador a = h.spawn(ModEntities.TITI_EMPERADOR, POS);
		a.empezarAccion(TitiEmperador.ATUSARSE_EL_BIGOTE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != TitiEmperador.ATUSARSE_EL_BIGOTE, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 900)
	public void seAgarraAlTronco(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int y = 2; y < 7; y++) {
			h.setBlock(new BlockPos(3, y, 3), net.minecraft.world.level.block.Blocks.OAK_LOG);
		}
		TitiEmperador p = h.spawn(ModEntities.TITI_EMPERADOR, new BlockPos(1, 2, 1));
		p.impaciente();
		Corral.cerca(h, p, new BlockPos(1, 2, 1));
		h.succeedWhen(() -> h.assertTrue(p.agarrado(), "agarrado al tronco"));
	}
}
