package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.CaracolGigante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CaracolGiganteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		CaracolGigante a = h.spawn(ModEntities.CARACOL_GIGANTE, POS);
		a.fijarVariante(1);
		CaracolGigante cria = (CaracolGigante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		CaracolGigante a = h.spawn(ModEntities.CARACOL_GIGANTE, POS);
		a.empezarAccion(CaracolGigante.RASPAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != CaracolGigante.RASPAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 300)
	public void seEscondeYVuelveASalir(final GameTestHelper h) {
		CaracolGigante c = h.spawn(ModEntities.CARACOL_GIGANTE, POS);
		c.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F);
		h.assertTrue(c.escondido(), "se mete en la concha");
		h.runAfterDelay(200, () -> {
			h.assertTrue(!c.escondido(), "y vuelve a salir");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 4000)
	public void subePorLaPared(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		for (int x = 0; x < 7; x++) {
			for (int y = 2; y < 5; y++) {
				h.setBlock(new BlockPos(x, y, 4), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		CaracolGigante c = h.spawn(ModEntities.CARACOL_GIGANTE, new BlockPos(3, 2, 2));
		double suelo = c.getY();
		net.minecraft.world.phys.Vec3 meta = h.absoluteVec(new net.minecraft.world.phys.Vec3(3.5, 5, 4.5));
		h.onEachTick(() -> c.getMoveControl().setWantedPosition(meta.x, meta.y, meta.z, 1.0));
		h.succeedWhen(() -> h.assertTrue(c.getY() > suelo + 1.5, "pared arriba; altura=" + (c.getY() - suelo)));
	}
}
