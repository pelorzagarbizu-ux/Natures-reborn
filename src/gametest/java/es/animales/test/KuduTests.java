package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Kudu;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.phys.Vec3;

public class KuduTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Kudu a = h.spawn(ModEntities.KUDU, POS);
		a.fijarVariante(1);
		Kudu cria = (Kudu) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Kudu a = h.spawn(ModEntities.KUDU, POS);
		a.empezarAccion(Kudu.RAMONEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Kudu.RAMONEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 60)
	public void saltaPorEncima(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int x = 0; x < 7; x++) {
			h.setBlock(new BlockPos(x, 2, 3), net.minecraft.world.level.block.Blocks.OAK_LEAVES);
		}
		Kudu k = h.spawn(ModEntities.KUDU, new BlockPos(3, 2, 1));
		Vec3 origen = h.absoluteVec(new Vec3(3.5, 2, 1.0)), meta = h.absoluteVec(new Vec3(3.5, 2, 6.0));
		h.runAfterDelay(5, () -> {
			k.setPos(origen);
			k.saltar(meta.subtract(origen));
		});
		h.succeedWhen(() -> h.assertTrue(k.position().subtract(origen).dot(meta.subtract(origen).normalize()) > 3.5, "al otro lado del seto: " + k.position().subtract(origen)));
	}
}
