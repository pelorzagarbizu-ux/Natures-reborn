package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.EscarabajoPelotero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class EscarabajoPeloteroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		EscarabajoPelotero a = h.spawn(ModEntities.ESCARABAJO_PELOTERO, POS);
		a.fijarVariante(1);
		EscarabajoPelotero cria = (EscarabajoPelotero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		EscarabajoPelotero a = h.spawn(ModEntities.ESCARABAJO_PELOTERO, POS);
		a.empezarAccion(EscarabajoPelotero.BAILAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != EscarabajoPelotero.BAILAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 900)
	public void haceSuBola(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.GRASS_BLOCK);
			}
		}
		EscarabajoPelotero a = h.spawn(ModEntities.ESCARABAJO_PELOTERO, new BlockPos(3, 2, 3));
		Corral.cerca(h, a, new BlockPos(3, 2, 3));
		h.onEachTick(() -> {
			if (h.getTick() == 10) {
				a.impaciente();
			}
		});
		final boolean[] vista = new boolean[1];
		h.onEachTick(() -> {
			if (a.conBola() && !vista[0]) {
				vista[0] = true;
				a.enterrar(h.getLevel());
			}
		});
		h.succeedWhen(() -> h.assertTrue(vista[0] && !a.conBola(), "hecha y enterrada"));
	}
}
