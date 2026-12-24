package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Tarantula;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TarantulaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Tarantula a = h.spawn(ModEntities.TARANTULA, POS);
		a.fijarVariante(1);
		Tarantula cria = (Tarantula) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Tarantula a = h.spawn(ModEntities.TARANTULA, POS);
		a.empezarAccion(Tarantula.LAMERSE_PATA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Tarantula.LAMERSE_PATA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void lanzaPelosYMuda(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Tarantula a = h.spawn(ModEntities.TARANTULA, new BlockPos(3, 2, 3));
		var b = h.spawnWithNoFreeWill(net.minecraft.world.entity.EntityTypes.PIG, new BlockPos(5, 2, 3));
		h.runAfterDelay(5, () -> {
			a.lanzarPelos(b);
			h.assertTrue(b.hasEffect(net.minecraft.world.effect.MobEffects.BLINDNESS), "pica");
			a.aMudar();
		});
		Corral.cerca(h, a, new BlockPos(3, 2, 3));
		h.succeedWhen(() -> h.assertTrue(a.mudas() == 1, "piel nueva"));
	}
}
