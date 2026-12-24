package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.BueyAlmizclero;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BueyAlmizcleroTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		BueyAlmizclero a = h.spawn(ModEntities.BUEY_ALMIZCLERO, POS);
		a.fijarVariante(1);
		BueyAlmizclero cria = (BueyAlmizclero) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		BueyAlmizclero a = h.spawn(ModEntities.BUEY_ALMIZCLERO, POS);
		a.empezarAccion(BueyAlmizclero.ESCARBAR_NIEVE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != BueyAlmizclero.ESCARBAR_NIEVE, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1500)
	public void cierranElCirculo(final GameTestHelper h) {
		java.util.List<BueyAlmizclero> m = new java.util.ArrayList<>();
		for (int i = 0; i < 4; i++) {
			m.add(h.spawn(ModEntities.BUEY_ALMIZCLERO, new BlockPos(1 + i % 2 * 2, 2, 1 + i / 2 * 2)));
		}
		m.forEach(b -> Corral.cerca(h, b, new BlockPos(2, 2, 2), new net.minecraft.world.phys.Vec3(2.5, 1, 2.5), 5.5));   // que nadie se vaya de paseo
		var tigre = h.spawnWithNoFreeWill(ModEntities.TIGRE, new BlockPos(8, 2, 8));
		h.succeedWhen(() -> h.assertTrue(m.stream().filter(BueyAlmizclero::enGuardia).count() >= 3 && tigre.isAlive(), "al menos tres en guardia"));
	}
}
