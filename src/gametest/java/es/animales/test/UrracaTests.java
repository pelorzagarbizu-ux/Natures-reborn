package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Urraca;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class UrracaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Urraca a = h.spawn(ModEntities.URRACA, POS);
		a.fijarVariante(1);
		Urraca cria = (Urraca) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Urraca a = h.spawn(ModEntities.URRACA, POS);
		a.empezarAccion(Urraca.GRAZNAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Urraca.GRAZNAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 1600)
	public void robaYEsconde(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.STONE);
			}
		}
		Urraca u = h.spawn(ModEntities.URRACA, POS);
		Corral.cerca(h, u, POS);
		var oro = h.spawnItem(net.minecraft.world.item.Items.GOLD_NUGGET, new BlockPos(5, 2, 5));
		boolean[] robo = {false};
		h.onEachTick(() -> {
			u.impaciente();
			robo[0] |= u.conBotin();
		});
		h.succeedWhen(() -> h.assertTrue(robo[0] && !oro.isAlive() && u.escondite() != null, "se lo lleva a su escondite"));
	}
}
