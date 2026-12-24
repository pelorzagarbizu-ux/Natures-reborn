package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.SalamandraFuego;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SalamandraFuegoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		SalamandraFuego a = h.spawn(ModEntities.SALAMANDRA_FUEGO, POS);
		a.fijarVariante(1);
		SalamandraFuego cria = (SalamandraFuego) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		SalamandraFuego a = h.spawn(ModEntities.SALAMANDRA_FUEGO, POS);
		a.empezarAccion(SalamandraFuego.MASTICAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != SalamandraFuego.MASTICAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 900)
	public void esperaALaLluvia(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		SalamandraFuego a = h.spawn(ModEntities.SALAMANDRA_FUEGO, new BlockPos(3, 2, 3));
		Corral.cerca(h, a, new BlockPos(3, 2, 3));
		h.succeedWhen(() -> h.assertTrue(a.escondida(), "sin lluvia no sale"));
	}
}
