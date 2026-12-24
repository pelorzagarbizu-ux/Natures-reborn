package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Tamandua;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class TamanduaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Tamandua a = h.spawn(ModEntities.TAMANDUA, POS);
		a.fijarVariante(1);
		Tamandua cria = (Tamandua) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Tamandua a = h.spawn(ModEntities.TAMANDUA, POS);
		a.empezarAccion(Tamandua.OLFATEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Tamandua.OLFATEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1200)
	public void abreElNidoDeTermitas(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		h.setBlock(new BlockPos(3, 2, 3), net.minecraft.world.level.block.Blocks.OAK_LOG);
		Tamandua t = h.spawn(ModEntities.TAMANDUA, POS);
		t.hambriento();
		Corral.cerca(h, t, POS);
		h.succeedWhen(() -> h.assertTrue(t.comiendoTermitas(), "con la lengua dentro"));
	}

	@GameTest
	public void siLoMolestanSePlanta(final GameTestHelper h) {
		Tamandua t = h.spawnWithNoFreeWill(ModEntities.TAMANDUA, POS);
		t.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F);
		h.assertTrue(t.plantado(), "brazos abiertos");
		h.succeed();
	}
}
