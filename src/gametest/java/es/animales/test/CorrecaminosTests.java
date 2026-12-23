package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Correcaminos;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class CorrecaminosTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Correcaminos a = h.spawn(ModEntities.CORRECAMINOS, POS);
		a.fijarVariante(1);
		Correcaminos cria = (Correcaminos) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Correcaminos a = h.spawn(ModEntities.CORRECAMINOS, POS);
		a.empezarAccion(Correcaminos.LEVANTAR_COLA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Correcaminos.LEVANTAR_COLA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 600)
	public void cazaEscorpiones(final GameTestHelper h) {
		h.spawn(ModEntities.CORRECAMINOS, POS);
		var presa = h.spawnWithNoFreeWill(ModEntities.ESCORPION, new BlockPos(4, 2, 4));
		h.succeedWhen(() -> h.assertTrue(!presa.isAlive(), "el escorpión ha caído"));
	}
}
