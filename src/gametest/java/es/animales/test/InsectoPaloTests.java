package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.InsectoPalo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class InsectoPaloTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		InsectoPalo a = h.spawn(ModEntities.INSECTO_PALO, POS);
		a.fijarVariante(1);
		InsectoPalo cria = (InsectoPalo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		InsectoPalo a = h.spawn(ModEntities.INSECTO_PALO, POS);
		a.empezarAccion(InsectoPalo.MECERSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != InsectoPalo.MECERSE, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void esUnaRama(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		InsectoPalo a = h.spawn(ModEntities.INSECTO_PALO, new BlockPos(3, 2, 3));
		Corral.cerca(h, a, new BlockPos(3, 2, 3));
		h.succeedWhen(() -> h.assertTrue(a.camuflado() && !a.canBeSeenAsEnemy(), "una ramita"));
	}
}
