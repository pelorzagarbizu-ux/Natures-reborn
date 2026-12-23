package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Secretario;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class SecretarioTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Secretario a = h.spawn(ModEntities.SECRETARIO, POS);
		a.fijarVariante(1);
		Secretario cria = (Secretario) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Secretario a = h.spawn(ModEntities.SECRETARIO, POS);
		a.empezarAccion(Secretario.OTEAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Secretario.OTEAR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 400)
	public void mataSerpientes(final GameTestHelper h) {
		Secretario s = h.spawn(ModEntities.SECRETARIO, POS);
		var serpiente = h.spawnWithNoFreeWill(ModEntities.SERPIENTE, new BlockPos(4, 2, 4));
		h.succeedWhen(() -> h.assertTrue(!serpiente.isAlive() && s.isAlive(), "a pisotones"));
	}
}
