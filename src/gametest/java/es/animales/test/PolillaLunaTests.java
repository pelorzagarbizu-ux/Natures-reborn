package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.PolillaLuna;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class PolillaLunaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		PolillaLuna a = h.spawn(ModEntities.POLILLA_LUNA, POS);
		a.fijarVariante(1);
		PolillaLuna cria = (PolillaLuna) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		PolillaLuna a = h.spawn(ModEntities.POLILLA_LUNA, POS);
		a.empezarAccion(PolillaLuna.OLER_LA_NOCHE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != PolillaLuna.OLER_LA_NOCHE, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void vaALaLuz(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		h.setBlock(new BlockPos(3, 3, 3), net.minecraft.world.level.block.Blocks.GLOWSTONE);
		PolillaLuna a = h.spawn(ModEntities.POLILLA_LUNA, new BlockPos(1, 3, 1));
		Corral.cerca(h, a, new BlockPos(1, 3, 1));
		h.onEachTick(() -> {
			if (a.luz() == null && h.getTick() % 20 == 0) {
				a.buscarLuz();
			}
		});
		h.succeedWhen(() -> h.assertTrue(h.getTick() > 100 && a.luz() != null && a.position().distanceTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(3.5, 3.5, 3.5))) < 3.5, "dando vueltas a la luz"));
	}
}
