package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Saiga;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SaigaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Saiga a = h.spawn(ModEntities.SAIGA, POS);
		a.fijarVariante(1);
		Saiga cria = (Saiga) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Saiga a = h.spawn(ModEntities.SAIGA, POS);
		a.empezarAccion(Saiga.OLFATEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Saiga.OLFATEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 100)
	public void siCorreUnaCorrenTodas(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		var a = h.spawn(ModEntities.SAIGA, POS);
		var b = h.spawn(ModEntities.SAIGA, new BlockPos(4, 2, 4));
		h.runAfterDelay(5, () -> a.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F));
		h.succeedWhen(() -> h.assertTrue(!b.getNavigation().isDone(), "la otra también sale corriendo"));
	}
}
