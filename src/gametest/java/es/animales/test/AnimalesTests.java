package es.animales.test;

import es.animales.ModEntities;
import es.animales.entity.Jabali;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;

/** Pruebas de comportamiento de los animales nuevos (aparte del erizo). */
public class AnimalesTests {
	private static final BlockPos POS = new BlockPos(1, 2, 1);

	@GameTest(maxTicks = 60)
	public void jabaliNoAtacaSolo(final GameTestHelper h) {
		Jabali j = h.spawn(ModEntities.JABALI, POS);
		h.makeMockPlayer(GameType.SURVIVAL);
		h.runAfterDelay(40, () -> {
			h.assertTrue(j.getTarget() == null, "un jabalí tranquilo no ataca");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 60)
	public void jabaliRespondeYAvisaALaPiara(final GameTestHelper h) {
		ServerLevel level = h.getLevel();
		Jabali a = h.spawn(ModEntities.JABALI, POS);
		Jabali b = h.spawn(ModEntities.JABALI, POS.east());
		Player p = h.makeMockServerPlayerInLevel();
		p.setPos(h.absoluteVec(new net.minecraft.world.phys.Vec3(1.5, 2, 3.5)));
		a.hurtServer(level, level.damageSources().playerAttack(p), 1.0F);
		h.runAfterDelay(10, () -> {
			h.assertTrue(a.getTarget() == p, "el jabalí golpeado va a por el jugador");
			h.assertTrue(b.getTarget() == p, "el otro jabalí de la piara también");
			h.succeed();
		});
	}
}
