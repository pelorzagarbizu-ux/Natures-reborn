package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Quokka;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class QuokkaTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Quokka a = h.spawn(ModEntities.QUOKKA, POS);
		a.fijarVariante(1);
		Quokka cria = (Quokka) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Quokka a = h.spawn(ModEntities.QUOKKA, POS);
		a.empezarAccion(Quokka.ERGUIRSE, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Quokka.ERGUIRSE, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void seDomesticaConFruta(final GameTestHelper h) {
		Quokka q = h.spawnWithNoFreeWill(ModEntities.QUOKKA, POS);
		h.assertTrue(q.domesticable() && q.comidaDomesticar(new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.APPLE)), "con manzanas");
		h.succeed();
	}
}
