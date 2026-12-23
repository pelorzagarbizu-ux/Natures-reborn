package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Gineta;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GinetaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Gineta a = h.spawn(ModEntities.GINETA, POS);
		a.fijarVariante(1);
		Gineta cria = (Gineta) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Gineta a = h.spawn(ModEntities.GINETA, POS);
		a.empezarAccion(Gineta.HACER_EL_PINO, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Gineta.HACER_EL_PINO, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void soloConejoLaDomestica(final GameTestHelper h) {
		Gineta g = h.spawnWithNoFreeWill(ModEntities.GINETA, POS);
		h.assertTrue(g.domesticable() && g.comidaDomesticar(new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.RABBIT)), "con conejo");
		h.succeed();
	}
}
