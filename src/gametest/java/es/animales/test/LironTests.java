package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Liron;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class LironTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Liron a = h.spawn(ModEntities.LIRON, POS);
		a.fijarVariante(1);
		Liron cria = (Liron) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Liron a = h.spawn(ModEntities.LIRON, POS);
		a.empezarAccion(Liron.ROER, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Liron.ROER, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void duermeDeDia(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Liron l = h.spawn(ModEntities.LIRON, POS);
		h.succeedWhen(() -> h.assertTrue(l.durmiendo() == es.animales.entity.Util.esDeDia(h.getLevel()) && l.tickCount > 80, "de día, a dormir"));
	}
}
