package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.EstrellaMar;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class EstrellaMarTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		EstrellaMar a = h.spawn(ModEntities.ESTRELLA_MAR, POS);
		a.fijarVariante(1);
		EstrellaMar cria = (EstrellaMar) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		EstrellaMar a = h.spawn(ModEntities.ESTRELLA_MAR, POS);
		a.empezarAccion(EstrellaMar.SALUDAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != EstrellaMar.SALUDAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 100)
	public void sueltaUnBrazo(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				for (int y = 1; y < 6; y++) {
					boolean borde = x == 0 || z == 0 || x == 6 || z == 6 || y == 1;
					h.setBlock(new BlockPos(x, y, z), borde ? net.minecraft.world.level.block.Blocks.STONE : net.minecraft.world.level.block.Blocks.WATER);
				}
			}
		}
		EstrellaMar a = h.spawn(ModEntities.ESTRELLA_MAR, new BlockPos(2, 2, 2));
		var b = h.spawn(ModEntities.CANGREJO, new BlockPos(4, 2, 4));
		h.runAfterDelay(10, () -> {
			h.assertTrue(a.brazo() == 0, "entera");
			a.hurtServer(h.getLevel(), h.getLevel().damageSources().mobAttack(b), 1.0F);
			h.assertTrue(a.isAlive() && a.brazo() > 0, "le falta un brazo");
			h.succeed();
		});
	}
}
