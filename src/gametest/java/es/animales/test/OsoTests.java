package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.OsoPardo;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.animal.pig.Pig;

public class OsoTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest
	public void criaSaleASusPadres(final GameTestHelper h) {
		OsoPardo a = h.spawn(ModEntities.OSO_PARDO, POS);
		a.fijarVariante(2);
		OsoPardo cria = (OsoPardo) a.getBreedOffspring(h.getLevel(), a);
		h.assertValueEqual(2, cria.variante(), "hereda la variante");
		h.succeed();
	}

	@GameTest
	public void unGolpeInterrumpeLaAccion(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		OsoPardo a = h.spawn(ModEntities.OSO_PARDO, POS);
		Pig z = h.spawn(EntityTypes.PIG, POS.east());
		a.empezarAccion(OsoPardo.SENTARSE, 100);
		a.hurtServer(level, level.damageSources().mobAttack(z), 1.0F);
		h.runAfterDelay(3, () -> {
			h.assertTrue(a.accion() == 0, "deja de estar sentado");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 80)
	public void laAccionTermina(final GameTestHelper h) {
		OsoPardo a = h.spawn(ModEntities.OSO_PARDO, POS);
		a.empezarAccion(OsoPardo.ESCARBAR, 10);
		h.runAfterDelay(30, () -> {
			h.assertTrue(a.accion() != OsoPardo.ESCARBAR, "termina sola");
			h.succeed();
		});
	}
}
