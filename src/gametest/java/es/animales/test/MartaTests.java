package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Marta;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MartaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Marta a = h.spawn(ModEntities.MARTA, POS);
		a.fijarVariante(1);
		Marta cria = (Marta) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Marta a = h.spawn(ModEntities.MARTA, POS);
		a.empezarAccion(Marta.OLFATEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Marta.OLFATEAR, "termina sola");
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
		Marta p = h.spawn(ModEntities.MARTA, new BlockPos(1, 2, 1));
		p.impaciente();
		Corral.cerca(h, p, new BlockPos(1, 2, 1));
		h.succeedWhen(() -> h.assertTrue(p.agarrado(), "agarrado al tronco"));
	}

	@GameTest(maxTicks = 4000)
	public void persigueALaArdillaPorElTronco(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int y = 2; y < 7; y++) {
			h.setBlock(new BlockPos(3, y, 3), net.minecraft.world.level.block.Blocks.OAK_LOG);
		}
		var a = h.spawn(ModEntities.ARDILLA, new BlockPos(4, 2, 4));
		Marta m = h.spawn(ModEntities.MARTA, POS);
		Corral.cerca(h, m, POS);
		Corral.cerca(h, a, new BlockPos(4, 2, 4));
		h.onEachTick(() -> {
			m.hambrienta();
			a.setHealth(a.getMaxHealth());
		});
		h.succeedWhen(() -> h.assertTrue(m.persiguiendo() && m.agarrado() && a.agarrado(), "las dos en el tronco"));
	}
}
