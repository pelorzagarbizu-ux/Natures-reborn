package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Basilisco;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BasiliscoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Basilisco a = h.spawn(ModEntities.BASILISCO, POS);
		a.fijarVariante(1);
		Basilisco cria = (Basilisco) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Basilisco a = h.spawn(ModEntities.BASILISCO, POS);
		a.empezarAccion(Basilisco.LUCIR_VELAS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Basilisco.LUCIR_VELAS, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void correSobreElAgua(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 4; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde || z < 2 ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		Basilisco b = h.spawn(ModEntities.BASILISCO, new BlockPos(3, 4, 1));
		net.minecraft.world.phys.Vec3 susto = h.absoluteVec(new net.minecraft.world.phys.Vec3(3.5, 4, -1));
		h.runAfterDelay(5, () -> b.salirDisparado(susto));
		h.succeedWhen(() -> h.assertTrue(b.sobreAgua() > 6 && b.esprintando() && !b.isInWater(), "por encima del agua: " + b.sobreAgua()));
	}
}
