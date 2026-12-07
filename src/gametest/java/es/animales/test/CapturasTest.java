package es.animales.test;

import es.animales.entity.Erizo;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.AABB;

/** Hace fotos del erizo dentro del juego para revisar el aspecto. No comprueba nada más. */
@SuppressWarnings("UnstableApiUsage")
public class CapturasTest implements FabricClientGameTest {
	private static final AABB ZONA = new AABB(-10, 145, -10, 10, 160, 10);

	private static List<Erizo> erizos(final MinecraftServer server) {
		List<Erizo> l = server.overworld().getEntitiesOfClass(Erizo.class, ZONA, e -> true);
		l.sort(Comparator.comparingDouble(Erizo::getX));
		return l;
	}

	@Override
	public void runTest(final ClientGameTestContext context) {
		try (TestSingleplayerContext sp = context.worldBuilder().create()) {
			TestServerContext server = sp.getServer();
			context.runOnClient(mc -> mc.options.hideGui = true);
			server.runCommand("time set 6000");
			server.runCommand("weather clear");
			server.runCommand("gamemode spectator @a");
			server.runCommand("fill -10 149 -10 10 149 10 minecraft:grass_block");
			server.runCommand("fill -10 150 -10 10 158 10 minecraft:air");
			server.runCommand("fill -10 150 3 10 150 3 minecraft:short_grass");

			// 1) primer plano, tres cuartos
			server.runCommand("summon animales:erizo 0.5 150 0.5 {NoAI:1b,Rotation:[145f,0f]}");
			server.runCommand("tp @a 1.6 151.0 -1.2 25 32");
			sp.getConnection().waitForChunksRender();
			context.waitTicks(40);
			context.takeScreenshot("erizo-1-tres-cuartos");

			// 2) perfil
			server.runCommand("tp @a -2.2 150.7 0.5 -90 18");
			context.waitTicks(20);
			context.takeScreenshot("erizo-2-perfil");

			// 3) grupo: adulto, cría, sentado (domesticado) y hecho bola
			server.runCommand("kill @e[type=animales:erizo]");
			server.runCommand("summon animales:erizo -2.5 150 0.5 {NoAI:1b,Rotation:[160f,0f]}");
			server.runCommand("summon animales:erizo -0.8 150 0.5 {NoAI:1b,Age:-24000,Rotation:[200f,0f]}");
			server.runCommand("summon animales:erizo 0.9 150 0.5 {NoAI:1b,Rotation:[180f,0f]}");
			server.runCommand("summon animales:erizo 2.6 150 0.5 {NoAI:1b,Rotation:[150f,0f]}");
			context.waitTicks(10);
			server.runOnServer(s -> {
				List<Erizo> l = erizos(s);
				ServerPlayer jugador = s.getPlayerList().getPlayers().get(0);
				Erizo sentado = l.get(2);
				sentado.tame(jugador);
				sentado.setOrderedToSit(true);
				sentado.setInSittingPose(true);
				l.get(3).hacerseBola();
			});
			server.runCommand("tp @a 0.2 151.6 -3.3 0 28");
			context.waitTicks(20);
			context.takeScreenshot("erizo-3-grupo");
		}
	}
}
