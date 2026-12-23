package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Orix;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class OrixTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Orix a = h.spawn(ModEntities.ORIX, POS);
		a.fijarVariante(1);
		Orix cria = (Orix) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Orix a = h.spawn(ModEntities.ORIX, POS);
		a.empezarAccion(Orix.ESGRIMA, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Orix.ESGRIMA, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 200)
	public void quienLoMuerdeSePincha(final GameTestHelper h) {
		Orix o = h.spawnWithNoFreeWill(ModEntities.ORIX, POS);
		var tigre = h.spawnWithNoFreeWill(ModEntities.TIGRE, new BlockPos(2, 2, 2));
		h.onEachTick(() -> {
			o.setHealth(o.getMaxHealth());
			o.invulnerableTime = 0;
			o.hurtServer(h.getLevel(), h.getLevel().damageSources().mobAttack(tigre), 1F);
		});
		h.succeedWhen(() -> h.assertTrue(tigre.getHealth() < tigre.getMaxHealth(), "se ha pinchado"));
	}
}
