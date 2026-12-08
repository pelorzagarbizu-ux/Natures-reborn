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
	private static final String[][] OTROS = { { "lince", "1.0" }, { "reno", "1.7", ",variante:0", "reno" }, { "reno", "1.7", ",variante:1", "reno_nariz_roja" },
		{ "hiena", "1.1" }, { "pavo_real", "1.2", ",variante:0", "pavo_real" }, { "pavo_real", "1.0", ",variante:1", "pava_real" }, { "buho", "0.8" },
		{ "oso_hormiguero", "1.3" }, { "oso_polar", "1.7" }, { "jaguar", "1.2", ",variante:0", "jaguar" }, { "jaguar", "1.2", ",variante:1", "jaguar_negro" },
		{ "avestruz", "2.2", ",variante:0", "avestruz" }, { "avestruz", "2.2", ",variante:1", "avestruz_hembra" }, { "manta_raya", "1.6" },
		{ "pez_payaso", "0.4" }, { "atun", "0.9" }, { "koi", "0.6" }, { "pez_espada", "1.2" }, { "pez_leon", "0.5" }, { "lenguado", "0.6" } };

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
				String nbt = OTROS[i].length > 2 ? OTROS[i][2] : "";
				String nom = OTROS[i].length > 3 ? OTROS[i][3] : id;
				double tam = Double.parseDouble(OTROS[i][1]);
				int est = 5 + i;
				if (id.equals("manta_raya") || es.animales.ModPeces.TODOS.containsKey(id)) {   // los de agua, en una pecera de cristal
					int x = est * SEP;
					server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 -3 %d 153 5 minecraft:glass hollow", x - 3, x + 3));
					server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 150 -2 %d 152 4 minecraft:water", x - 2, x + 2));
				}
				invocar(server, "animales:" + id, est, nbt);
				server.runCommand(String.format(java.util.Locale.ROOT,
					"summon animales:%s %.2f 150 3.0 {NoAI:1b,PersistenceRequired:1b,Age:-24000,Rotation:[200f,0f]%s}", id, est * SEP + 0.5 - tam, nbt));
			}
			ctx.waitTicks(30);
			for (int i = 0; i < OTROS.length; i++) {
				String id = OTROS[i][0];
				String nbt = OTROS[i].length > 2 ? OTROS[i][2] : "";
				String nom = OTROS[i].length > 3 ? OTROS[i][3] : id;
				double tam = Double.parseDouble(OTROS[i][1]);
				int est = 5 + i;
				server.runCommand("tp @a " + (est * SEP) + " 152 -3");
				sp.getConnection().waitForChunksRender();
				foto(ctx, server, est, 1.5 * tam + 0.6, 0.5 * tam, nom + "-1-adulto");
				double x = est * SEP + 0.5;
				server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.2f %.2f 0.5 facing %.2f %.2f 0.5",
					x - 1.9 * tam - 0.4, 150 + 0.2 * tam, x, 150 + 0.4 * tam - 1.55));
				ctx.waitTicks(10);
				ctx.takeScreenshot(nom + "-2-perfil");
				server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.2f %.2f %.2f facing %.2f 148.75 3.0",
					x - tam + 1.2, 150.6, 3.0 - 1.6, x - tam));
				ctx.waitTicks(10);
				ctx.takeScreenshot(nom + "-3-cria");
			}

			// presa de castor hecha con el comando, en un terreno de tierra
			int px = -80;
			server.runCommand("tp @a " + px + " 160 0");
			ctx.waitTicks(10);
			sp.getConnection().waitForChunksRender();
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 140 -14 %d 149 14 minecraft:dirt", px - 14, px + 14));
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 -14 %d 149 14 minecraft:grass_block", px - 14, px + 14));
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 150 -14 %d 165 14 minecraft:air", px - 14, px + 14));
			server.runCommand("gamemode creative @a");
			server.runCommand("tp @a " + px + " 150 0");
			ctx.waitTicks(5);
			server.runCommand("execute positioned " + px + " 150 0 run animales presa grande");
			ctx.waitTicks(40);
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %d 158 -12 facing %d 149 0", px + 8, px));
			ctx.waitTicks(30);
			ctx.takeScreenshot("presa-1-arriba");
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %d 152 10 facing %d 149 0", px - 9, px));
			ctx.waitTicks(20);
			ctx.takeScreenshot("presa-2-lado");

			// armaduras en soportes y la mesa de curtido
			int ax = -40;
			server.runCommand("tp @a " + ax + " 152 -3");
			ctx.waitTicks(10);
			sp.getConnection().waitForChunksRender();
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 -14 %d 149 5 minecraft:grass_block", ax - 6, ax + 6));
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 150 -5 %d 156 5 minecraft:air", ax - 6, ax + 6));
			String[] sets = { "polar", "sabana", "escamas", "coloso" };
			for (int k = 0; k < 4; k++) {
				String st = sets[k];
				server.runCommand(String.format(java.util.Locale.ROOT,
					"summon armor_stand %d 150 0.5 {Rotation:[180f,0f],ShowArms:1b,equipment:{head:{id:\"animales:casco_%s\"},chest:{id:\"animales:peto_%s\"},"
						+ "legs:{id:\"animales:pantalon_%s\"},feet:{id:\"animales:botas_%s\"}}}", ax - 4 + k * 2, st, st, st, st));
			}
			server.runCommand(String.format(java.util.Locale.ROOT,
				"summon armor_stand %d 150 0.5 {Rotation:[180f,0f],equipment:{feet:{id:\"animales:botas_plumas\"},mainhand:{id:\"animales:arpon_morsa\"},offhand:{id:\"animales:escudo_caparazon\"}}}",
				ax + 4));
			server.runCommand("setblock " + (ax + 5) + " 150 3 animales:mesa_curtido");
			ctx.waitTicks(20);
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f 151.6 -4.5 facing %.1f 150.8 0.5", ax + 0.5, ax + 0.5));
			ctx.waitTicks(20);
			ctx.takeScreenshot("armaduras-1");
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f 151.4 -1.8 facing %.1f 151.0 0.5", ax - 2.0, ax - 2.0));
			ctx.waitTicks(15);
			ctx.takeScreenshot("armaduras-2-cerca");
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f 151.4 -1.8 facing %.1f 151.0 0.5", ax + 2.0, ax + 2.0));
			ctx.waitTicks(15);
			ctx.takeScreenshot("armaduras-3-cerca");

			// panda rojo enroscado en el cuello (vista en tercera persona desde delante)
			server.runCommand("tp @a " + ax + " 150 -9 facing " + ax + " 150 -20");
			server.runCommand("summon animales:panda_rojo " + ax + " 150 -8 {PersistenceRequired:1b}");
			ctx.waitTicks(5);
			server.runOnServer(s -> {
				ServerPlayer j = s.getPlayerList().getPlayers().getFirst();
				es.animales.entity.PandaRojo pr = s.overworld().getEntitiesOfClass(es.animales.entity.PandaRojo.class,
					j.getBoundingBox().inflate(4), e -> true).getFirst();
				pr.tame(j);
				pr.subirAlDueno();
			});
			ctx.runOnClient(c -> c.options.setCameraType(net.minecraft.client.CameraType.THIRD_PERSON_FRONT));
			ctx.waitTicks(30);
			ctx.takeScreenshot("panda-rojo-cuello");
			ctx.runOnClient(c -> c.options.setCameraType(net.minecraft.client.CameraType.THIRD_PERSON_BACK));
			ctx.waitTicks(10);
			ctx.takeScreenshot("panda-rojo-cuello-espalda");
			ctx.runOnClient(c -> c.options.setCameraType(net.minecraft.client.CameraType.FIRST_PERSON));

			// león y leona juntos, y el camaleón verde de cerca
			server.runCommand("gamemode spectator @a");
			server.runCommand(String.format(java.util.Locale.ROOT, "summon animales:leon %d 150 6 {NoAI:1b,PersistenceRequired:1b,Rotation:[150f,0f],macho:1b}", ax - 2));
			server.runCommand(String.format(java.util.Locale.ROOT, "summon animales:leon %d 150 6 {NoAI:1b,PersistenceRequired:1b,Rotation:[210f,0f],macho:0b}", ax + 2));
			server.runCommand(String.format(java.util.Locale.ROOT, "summon animales:camaleon %.1f 150 3 {NoAI:1b,PersistenceRequired:1b,Rotation:[150f,0f]}", ax + 0.5));
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 0 %d 149 9 minecraft:grass_block", ax - 6, ax + 6));
			ctx.waitTicks(20);
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f 152 0 facing %.1f 150.6 6", ax + 0.5, ax + 0.5));
			ctx.waitTicks(20);
			ctx.takeScreenshot("leon-y-leona");
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.2f 150.7 2.0 facing %.2f 149.9 3", ax + 1.3, ax + 0.5));
			ctx.waitTicks(15);
			ctx.takeScreenshot("camaleon-cerca");
		}
	}
}
