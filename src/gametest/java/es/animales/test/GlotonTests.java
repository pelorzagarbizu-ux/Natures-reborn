package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Gloton;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class GlotonTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		Gloton a = h.spawn(ModEntities.GLOTON, POS);
		a.fijarVariante(1);
		Gloton cria = (Gloton) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		Gloton a = h.spawn(ModEntities.GLOTON, POS);
		a.empezarAccion(Gloton.GRUNIR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != Gloton.GRUNIR, "termina sola");
			h.succeed();
		});
	}

	@GameTest
	public void aguantaALosGrandes(final GameTestHelper h) {
		Gloton g = h.spawnWithNoFreeWill(ModEntities.GLOTON, POS);
		var oso = h.spawnWithNoFreeWill(ModEntities.OSO_PARDO, new BlockPos(3, 2, 3));
		g.hurtServer(h.getLevel(), h.getLevel().damageSources().mobAttack(oso), 10F);
		h.assertTrue(g.getMaxHealth() - g.getHealth() <= 5.01F, "de los grandes recibe la mitad");
		h.succeed();
	}
}
