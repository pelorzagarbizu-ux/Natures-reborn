package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.DragonVolador;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class DragonVoladorTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		DragonVolador a = h.spawn(ModEntities.DRAGON_VOLADOR, POS);
		a.fijarVariante(1);
		DragonVolador cria = (DragonVolador) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		DragonVolador a = h.spawn(ModEntities.DRAGON_VOLADOR, POS);
		a.empezarAccion(DragonVolador.SACAR_PAPADA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != DragonVolador.SACAR_PAPADA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 3000)
	public void planeaDeTroncoEnTronco(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int y = 2; y < 7; y++) {
			h.setBlock(new BlockPos(1, y, 3), net.minecraft.world.level.block.Blocks.JUNGLE_LOG);
			h.setBlock(new BlockPos(6, y, 3), net.minecraft.world.level.block.Blocks.JUNGLE_LOG);
		}
		DragonVolador d = h.spawn(ModEntities.DRAGON_VOLADOR, new BlockPos(3, 2, 1));
		d.impaciente();
		Corral.cerca(h, d, new BlockPos(3, 2, 1));
		boolean[] v = {false};
		h.onEachTick(() -> v[0] |= d.saltando());
		h.succeedWhen(() -> h.assertTrue(v[0], "ha planeado"));
	}
}
