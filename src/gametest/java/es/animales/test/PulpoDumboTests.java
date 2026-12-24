package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.PulpoDumbo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PulpoDumboTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		PulpoDumbo a = h.spawn(ModEntities.PULPO_DUMBO, POS);
		a.fijarVariante(1);
		PulpoDumbo cria = (PulpoDumbo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		PulpoDumbo a = h.spawn(ModEntities.PULPO_DUMBO, POS);
		a.empezarAccion(PulpoDumbo.SALUDAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != PulpoDumbo.SALUDAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 100)
	public void siLeDanSeLePasaLaCuriosidad(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		PulpoDumbo a = h.spawn(ModEntities.PULPO_DUMBO, new BlockPos(3, 3, 3));
		a.curiosear(300);
		h.runAfterDelay(10, () -> {
			h.assertTrue(a.curioso(), "viene a ver");
			a.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1.0F);
			h.assertTrue(!a.curioso(), "se va");
			h.succeed();
		});
	}
}
