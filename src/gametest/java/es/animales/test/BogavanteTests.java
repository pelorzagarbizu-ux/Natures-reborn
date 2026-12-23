package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Bogavante;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class BogavanteTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Bogavante a = h.spawn(ModEntities.BOGAVANTE, POS);
		a.fijarVariante(1);
		Bogavante cria = (Bogavante) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Bogavante a = h.spawn(ModEntities.BOGAVANTE, POS);
		a.empezarAccion(Bogavante.CHASCAR_PINZAS, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Bogavante.CHASCAR_PINZAS, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void vaPorElFondoYHuyeHaciaAtras(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		Bogavante b = h.spawn(ModEntities.BOGAVANTE, new BlockPos(3, 4, 3));
		h.runAfterDelay(100, () -> {
			h.assertTrue(b.onGround() && b.isInWater(), "se ha hundido hasta el fondo");
			b.hurtServer(h.getLevel(), h.getLevel().damageSources().generic(), 1F);
			h.assertTrue(b.huyendo(), "coletazo");
		});
		h.runAfterDelay(150, () -> {
			h.assertTrue(!b.huyendo() && b.isAlive(), "y se le pasa");
			h.succeed();
		});
	}
}
