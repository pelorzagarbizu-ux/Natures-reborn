package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Cuervo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CuervoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Cuervo a = h.spawn(ModEntities.CUERVO, POS);
		a.fijarVariante(1);
		Cuervo cria = (Cuervo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Cuervo a = h.spawn(ModEntities.CUERVO, POS);
		a.empezarAccion(Cuervo.LADEAR_CABEZA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Cuervo.LADEAR_CABEZA, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void traeCosasBrillantes(final GameTestHelper h) {
		Cuervo c = h.spawnWithNoFreeWill(ModEntities.CUERVO, POS);
		h.assertTrue(c.domesticable() && c.seSubeAlDueno() && c.comidaDomesticar(new net.minecraft.world.item.ItemStack(es.animales.ModItems.GUSANO)), "con gusanos, y al hombro");
		for (int i = 0; i < 50; i++) {
			h.assertTrue(!c.regalo().isEmpty(), "siempre trae algo");
		}
		h.succeed();
	}
}
