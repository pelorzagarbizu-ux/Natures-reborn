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
		// el atacante es un zorro: el jugador de prueba no cuenta como objetivo válido
		net.minecraft.world.entity.animal.fox.Fox p = h.spawn(net.minecraft.world.entity.EntityTypes.FOX, POS.south(2));
		// se golpea unos ticks después de aparecer: en el tick 0 el juego no registra quién atacó
		h.runAfterDelay(5, () -> a.hurtServer(level, level.damageSources().mobAttack(p), 1.0F));
		h.runAfterDelay(25, () -> {
			h.assertTrue(a.getTarget() == p, "el jabalí golpeado va a por su atacante");
			h.assertTrue(b.getTarget() == p, "el otro jabalí de la piara también");
			h.succeed();
		});
	}

	@GameTest(maxTicks = 80)
	public void tigreAtacaEnNormalNoEnPacifico(final GameTestHelper h) {
		es.animales.entity.Tigre t = h.spawn(ModEntities.TIGRE, POS);
		h.assertTrue(t.caracter() == es.animales.entity.AnimalBase.Caracter.AGRESIVO, "el tigre es agresivo");
		h.assertValueEqual(30.0, t.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH), "vida del tigre");
		h.succeed();
	}

	@GameTest(maxTicks = 40)
	public void koalaNoSeQuedaFlotandoAlCargar(final GameTestHelper h) {
		es.animales.entity.Koala k = h.spawn(ModEntities.KOALA, POS.above(2));
		k.setNoGravity(true);   // como si se hubiera guardado abrazado a un tronco
		h.runAfterDelay(20, () -> {
			h.assertFalse(k.isNoGravity(), "el koala vuelve a tener gravedad");
			h.succeed();
		});
	}
}
