package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.RapeAbisal;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class RapeAbisalTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		RapeAbisal a = h.spawn(ModEntities.RAPE_ABISAL, POS);
		a.fijarVariante(1);
		RapeAbisal cria = (RapeAbisal) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		RapeAbisal a = h.spawn(ModEntities.RAPE_ABISAL, POS);
		a.empezarAccion(RapeAbisal.AGITAR_FAROL, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != RapeAbisal.AGITAR_FAROL, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void elFarolAtraeAlPez(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		RapeAbisal a = h.spawn(ModEntities.RAPE_ABISAL, new BlockPos(1, 3, 1));
		var pez = h.spawn(net.minecraft.world.entity.EntityTypes.COD, new BlockPos(5, 3, 5));
		h.onEachTick(a::hambriento);
		h.succeedWhen(() -> h.assertTrue(!pez.isAlive(), "pescado"));
	}
}
