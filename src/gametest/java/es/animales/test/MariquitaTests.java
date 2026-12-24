package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Mariquita;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class MariquitaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Mariquita a = h.spawn(ModEntities.MARIQUITA, POS);
		a.fijarVariante(1);
		Mariquita cria = (Mariquita) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Mariquita a = h.spawn(ModEntities.MARIQUITA, POS);
		a.empezarAccion(Mariquita.OTEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Mariquita.OTEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 2400)
	public void cuidaElHuerto(final GameTestHelper h) {
		for (int x = 0; x < 7; x++) {
			for (int z = 0; z < 7; z++) {
				h.setBlock(new BlockPos(x, 1, z), net.minecraft.world.level.block.Blocks.FARMLAND);
			}
		}
		for (int x = 2; x < 5; x++) {
			for (int z = 2; z < 5; z++) {
				h.setBlock(new BlockPos(x, 2, z), net.minecraft.world.level.block.Blocks.WHEAT);
			}
		}
		Mariquita a = h.spawn(ModEntities.MARIQUITA, new BlockPos(1, 3, 1));
		a.impaciente();
		Corral.cerca(h, a, new BlockPos(1, 2, 1));
		h.succeedWhen(() -> h.assertTrue(a.posado() || a.accion() == Mariquita.COMER_PULGONES, "sobre el trigo"));
	}
}
