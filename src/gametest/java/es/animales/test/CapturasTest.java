package es.animales.test;

import es.animales.entity.Erizo;
import java.util.List;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.AABB;

/** Fotos de cerca de cada animal dentro del juego, para revisar el aspecto. */
@SuppressWarnings("UnstableApiUsage")
public class CapturasTest implements FabricClientGameTest {
	/** Cada animal se coloca en su propia "estación" a lo largo del eje x, separadas 8 bloques. */
	private static final int SEP = 8;
	/** id y tamaño aproximado (en bloques) de cada animal que se fotografía. */
	private static final String[][] OTROS = { { "jabali", "1.0" }, { "tigre", "1.4" }, { "nutria", "0.8" }, { "flamenco", "1.5" }, { "koala", "0.9" }, { "canguro", "1.5" }, { "jirafa", "2.8" }, { "ardilla", "0.6" }, { "foca", "0.9" }, { "tortuga_gigante", "1.1" }, { "bisonte", "2.0" }, { "hipopotamo", "1.6" }, { "tejon", "0.8" }, { "alce", "2.5" }, { "aguila", "0.9" }, { "mofeta", "0.7" }, { "oso_pardo", "1.6" }, { "leopardo_nieves", "1.3" }, { "serpiente", "0.8" }, { "lobo_artico", "1.1" }, { "calamar_gigante", "1.8" }, { "komodo", "1.4" } };

	private static <T extends Mob> T en(final MinecraftServer s, final Class<T> clase, final int estacion) {
		double x = estacion * SEP + 0.5;
		List<T> l = s.overworld().getEntitiesOfClass(clase, new AABB(x - 2, 145, -2, x + 2, 160, 3), e -> true);
		return l.getFirst();
	}

	private static void invocar(final TestServerContext server, final String id, final int estacion, final String nbt) {
		server.runCommand("summon " + id + " " + (estacion * SEP + 0.5) + " 150 0.5 {NoAI:1b,PersistenceRequired:1b,Rotation:[150f,0f]" + nbt + "}");
	}

	private static void foto(final ClientGameTestContext ctx, final TestServerContext server, final int estacion,
			final double dist, final double alto, final String nombre) {
		double x = estacion * SEP + 0.5;
		// cámara delante-derecha, mirando al animal
		server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.2f %.2f %.2f facing %.2f %.2f 0.5",
			x + dist * 0.55, 150 + alto, 0.5 - dist * 0.85, x, 150.25 - 1.55));
		ctx.waitTicks(12);
		ctx.takeScreenshot(nombre);
	}

	@Override
	public void runTest(final ClientGameTestContext ctx) {
		try (TestSingleplayerContext sp = ctx.worldBuilder().create()) {
			TestServerContext server = sp.getServer();
			server.runCommand("gamerule send_command_feedback false");
			server.runCommand("gamerule show_advancement_messages false");
			server.runCommand("time set 6000");
			server.runCommand("weather clear");
			server.runCommand("gamemode spectator @a");
			// una plataforma de hierba por estación (se carga la zona antes de rellenarla)
			for (int est = 0; est < 5 + OTROS.length; est++) {
				int x = est * SEP;
				server.runCommand("tp @a " + x + " 152 -3");
				ctx.waitTicks(10);
				sp.getConnection().waitForChunksRender();
				server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 -5 %d 149 7 minecraft:grass_block", x - 4, x + 4));
				server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 150 -5 %d 158 7 minecraft:air", x - 4, x + 4));
				server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 -12 %d 149 -6 minecraft:grass_block", x - 4, x + 4));
			}
			server.runCommand("tp @a 0.5 152 -3");
			sp.getConnection().waitForChunksRender();

			// erizo: adulto, cría, sentado y bola
			invocar(server, "animales:erizo", 0, "");
			invocar(server, "animales:erizo", 1, ",Age:-24000");
			invocar(server, "animales:erizo", 2, "");
			invocar(server, "animales:erizo", 3, "");
			ctx.waitTicks(5);
			server.runOnServer(s -> {
				ServerPlayer j = s.getPlayerList().getPlayers().getFirst();
				Erizo sentado = en(s, Erizo.class, 2);
				sentado.tame(j);
				sentado.setOrderedToSit(true);
				sentado.setInSittingPose(true);
			});
			ctx.waitTicks(220); // que se borren los mensajes del chat

			foto(ctx, server, 0, 1.6, 0.7, "erizo-1-adulto");
			foto(ctx, server, 0, 1.4, 0.15, "erizo-2-cara");
			server.runCommand("tp @a 0.5 150.5 -1.5");
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.2f 150.6 0.5 facing 0.5 148.75 0.5", 0.5 - 1.8));
			ctx.waitTicks(12);
			ctx.takeScreenshot("erizo-3-perfil");
			foto(ctx, server, 1, 1.3, 0.5, "erizo-4-cria");
			foto(ctx, server, 2, 1.5, 0.6, "erizo-5-sentado");
			server.runOnServer(s -> en(s, Erizo.class, 3).hacerseBola(400));
			foto(ctx, server, 3, 1.5, 0.6, "erizo-6-bola");

			// resto de animales: adulto en su estación y cría al lado
			for (int i = 0; i < OTROS.length; i++) {
				String id = OTROS[i][0];
				double tam = Double.parseDouble(OTROS[i][1]);
				int est = 5 + i;
				invocar(server, "animales:" + id, est, "");
				server.runCommand(String.format(java.util.Locale.ROOT,
					"summon animales:%s %.2f 150 3.0 {NoAI:1b,PersistenceRequired:1b,Age:-24000,Rotation:[200f,0f]}", id, est * SEP + 0.5 - tam));
			}
			ctx.waitTicks(30);
			for (int i = 0; i < OTROS.length; i++) {
				String id = OTROS[i][0];
				double tam = Double.parseDouble(OTROS[i][1]);
				int est = 5 + i;
				server.runCommand("tp @a " + (est * SEP) + " 152 -3");
				sp.getConnection().waitForChunksRender();
				foto(ctx, server, est, 1.5 * tam + 0.6, 0.5 * tam, id + "-1-adulto");
				double x = est * SEP + 0.5;
				server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.2f %.2f 0.5 facing %.2f %.2f 0.5",
					x - 1.9 * tam - 0.4, 150 + 0.2 * tam, x, 150 + 0.4 * tam - 1.55));
				ctx.waitTicks(10);
				ctx.takeScreenshot(id + "-2-perfil");
				server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.2f %.2f %.2f facing %.2f 148.75 3.0",
					x - tam + 1.2, 150.6, 3.0 - 1.6, x - tam));
				ctx.waitTicks(10);
				ctx.takeScreenshot(id + "-3-cria");
			}
		}
	}
}
