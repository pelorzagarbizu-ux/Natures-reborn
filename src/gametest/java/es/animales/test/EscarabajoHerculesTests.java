package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.EscarabajoHercules;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class EscarabajoHerculesTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		EscarabajoHercules a = h.spawn(ModEntities.ESCARABAJO_HERCULES, POS);
		a.fijarVariante(1);
		EscarabajoHercules cria = (EscarabajoHercules) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		EscarabajoHercules a = h.spawn(ModEntities.ESCARABAJO_HERCULES, POS);
		a.empezarAccion(EscarabajoHercules.ENSENAR_CUERNO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != EscarabajoHercules.ENSENAR_CUERNO, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void elDueloLevantaAlOtro(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		EscarabajoHercules a = h.spawn(ModEntities.ESCARABAJO_HERCULES, new BlockPos(2, 2, 3)), b = h.spawn(ModEntities.ESCARABAJO_HERCULES, new BlockPos(4, 2, 3));
		a.retar(b);
		EscarabajoHercules pierde = a.gana() ? b : a;
		double suelo = pierde.getY();
		boolean[] arriba = new boolean[1];
		h.onEachTick(() -> arriba[0] |= pierde.getY() > suelo + 0.4);
		h.runAfterDelay(140, () -> {
			h.assertTrue(arriba[0], "el que pierde sube por los aires");
			h.assertTrue(!a.enDuelo() && !b.enDuelo() && a.isAlive() && b.isAlive(), "y nadie sale herido");
			h.succeed();
		});
	}
}
