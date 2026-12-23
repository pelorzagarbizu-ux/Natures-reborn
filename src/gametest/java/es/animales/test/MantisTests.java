package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Mantis;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MantisTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Mantis a = h.spawn(ModEntities.MANTIS, POS);
		a.fijarVariante(1);
		Mantis cria = (Mantis) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Mantis a = h.spawn(ModEntities.MANTIS, POS);
		a.empezarAccion(Mantis.ZARPAZOS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Mantis.ZARPAZOS, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 500)
	public void tomaElColorDelSitio(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.COARSE_DIRT);
			}
		}
		Mantis m = h.spawn(ModEntities.MANTIS, new BlockPos(3, 2, 3));
		m.fijarVariante(0);
		h.onEachTick(m::saltarEspera);
		h.succeedWhen(() -> h.assertTrue(m.variante() == 1, "parda en la tierra; al acecho=" + m.alAcecho() + " suelo=" + m.onGround() + " " + m.level().getBlockState(m.blockPosition().below())));
	}
}
