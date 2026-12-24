package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.RanaDardo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;

public class RanaDardoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		RanaDardo a = h.spawn(ModEntities.RANA_DARDO, POS);
		a.fijarVariante(1);
		RanaDardo cria = (RanaDardo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(1, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		RanaDardo a = h.spawn(ModEntities.RANA_DARDO, POS);
		a.empezarAccion(RanaDardo.PRESUMIR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != RanaDardo.PRESUMIR, "termina sola");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 60)
	public void envenenaAlQueLaToca(final GameTestHelper h) {
		RanaDardo a = h.spawn(ModEntities.RANA_DARDO, new BlockPos(1, 2, 1));
		var b = h.spawn(net.minecraft.world.entity.EntityTypes.PIG, new BlockPos(3, 2, 3));
		a.hurtServer(h.getLevel(), h.getLevel().damageSources().mobAttack(b), 1.0F);
		h.assertTrue(b.hasEffect(net.minecraft.world.effect.MobEffects.POISON), "veneno");
		h.succeed();
	}
}
