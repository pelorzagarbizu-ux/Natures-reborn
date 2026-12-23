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
	private static final String[][] OTROS = "antiguos".equals(System.getenv("CAPTURAS_LOTE")) ? new String[][] {
		{ "jabali", "1.0" }, { "tigre", "1.4" }, { "nutria", "0.8" }, { "flamenco", "1.3" },
		{ "koala", "0.8" }, { "jirafa", "3.6" }, { "ardilla", "0.4" },
		{ "foca", "1.2" }, { "tortuga_gigante", "1.2" }, { "bisonte", "1.8" }, { "hipopotamo", "1.7" },
		{ "tejon", "0.8" }, { "alce", "2.0" }, { "aguila", "0.9" }, { "mofeta", "0.5" },
		{ "oso_pardo", "1.6" }, { "leopardo_nieves", "1.2" }, { "serpiente", "1.2" }, { "lobo_artico", "1.0" },
		{ "calamar_gigante", "3.0" }, { "komodo", "1.2" }, { "castor", "0.7" }, { "leon", "1.4" },
		{ "cebra", "1.4" }, { "elefante", "3.0" }, { "rinoceronte", "2.0" }, { "guepardo", "1.2" },
		{ "suricata", "0.5" }, { "escorpion", "0.4" }, { "gorila", "1.6" }, { "perezoso", "0.8" },
		{ "tucan", "0.6" }, { "camaleon", "0.5" }, { "cocodrilo", "1.8" }, { "capibara", "0.9" },
		{ "ornitorrinco", "0.6" }, { "tiburon", "2.5" }, { "pulpo", "1.0" }, { "pinguino", "0.9" },
		{ "morsa", "1.8" }, { "mapache", "0.7" }, { "pinguino_macaroni", "0.8" }, { "panda_rojo", "0.7" },
		{ "lince", "1.0" }, { "reno", "1.6" }, { "hiena", "1.2" }, { "pavo_real", "1.1" },
		{ "buho", "0.6" }, { "oso_hormiguero", "1.4" }, { "oso_polar", "2.2" }, { "jaguar", "1.3" },
		{ "avestruz", "2.0" }, { "manta_raya", "2.0" } } : new String[][] {
		{ "orangutan", "1.4" }, { "chimpance", "1.1" }, { "lemur", "0.7" }, { "okapi", "1.7" },
		{ "tapir", "1.3" }, { "nu", "1.6" }, { "bufalo", "1.8" }, { "gacela", "1.1" },
		{ "ciervo", "1.6", ",variante:0", "ciervo" }, { "ciervo", "1.5", ",variante:1", "cierva" }, { "cabra_montes", "1.2" }, { "yak", "1.8" },
		{ "lobo_iberico", "1.1" }, { "puma", "1.2" }, { "caracal", "1.0" }, { "fenec", "0.6" },
		{ "pangolin", "0.8" }, { "puercoespin", "0.8" }, { "demonio_tasmania", "0.8" }, { "wombat", "0.9" },
		{ "equidna", "0.6" }, { "tejon_miel", "0.9" }, { "marmota", "0.7" }, { "liebre_artica", "0.7", ",variante:0", "liebre_artica" },
		{ "liebre_artica", "0.7", ",variante:1", "liebre_parda" }, { "kiwi", "0.6" }, { "casuario", "2.0" }, { "pelicano", "1.2" },
		{ "ciguena", "1.5" }, { "condor", "1.3" }, { "frailecillo", "0.6" }, { "colibri", "0.4" },
		{ "martin_pescador", "0.5" }, { "cisne", "1.3" }, { "iguana_marina", "0.9" }, { "anaconda", "1.5" },
		{ "cobra", "1.0" }, { "orca", "2.6" }, { "ballena", "5.0" }, { "narval", "2.2" },
		{ "medusa", "1.0" }, { "cangrejo", "0.7" } };
	private static final java.util.Set<String> AGUA = java.util.Set.of("orca", "ballena", "narval", "medusa", "manta_raya", "calamar_gigante", "tiburon", "pulpo");

	private static <T extends Mob> T en(final MinecraftServer s, final Class<T> clase, final int estacion) {
		double x = estacion * SEP + 0.5;
		List<T> l = s.overworld().getEntitiesOfClass(clase, new AABB(x - 2, 145, -2, x + 2, 160, 3), e -> true);
		return l.getFirst();
	}

	private static void invocar(final TestServerContext server, final String id, final int estacion, final String nbt) {
		server.runCommand("summon " + id + " " + (estacion * SEP + 0.5) + " 150 0.5 {NoAI:1b,Invulnerable:1b,PersistenceRequired:1b,Rotation:[150f,0f]" + nbt + "}");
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

	/** Revisión de las armaduras puestas en soportes (lote "armaduras"). */
	private static void armaduras(final ClientGameTestContext ctx) {
		try (TestSingleplayerContext sp = ctx.worldBuilder().create()) {
			TestServerContext server = sp.getServer();
			server.runCommand("gamerule send_command_feedback false");
			server.runCommand("time set 6000");
			server.runCommand("weather clear");
			server.runCommand("gamemode spectator @a");
			server.runCommand("tp @a 4 152 -4");
			ctx.waitTicks(10);
			sp.getConnection().waitForChunksRender();
			server.runCommand("fill -2 149 -8 12 149 6 minecraft:grass_block");
			server.runCommand("fill -2 150 -8 12 158 6 minecraft:air");
			String[] juegos = { "polar", "sabana", "escamas", "coloso" };
			for (int i = 0; i < juegos.length; i++) {
				String j = juegos[i];
				server.runCommand(String.format(java.util.Locale.ROOT, "summon armor_stand %d.5 150 0.5 {NoGravity:1b,ShowArms:1b,NoBasePlate:1b,Rotation:[160f,0f],"
					+ "equipment:{head:{id:\"animales:casco_%s\"},chest:{id:\"animales:peto_%s\"},legs:{id:\"animales:pantalon_%s\"},feet:{id:\"animales:botas_%s\"}}}",
					i * 2, j, j, j, j));
			}
			server.runCommand("summon armor_stand 8.5 150 0.5 {NoGravity:1b,ShowArms:1b,NoBasePlate:1b,Rotation:[160f,0f],equipment:{feet:{id:\"animales:botas_plumas\"}}}");
			ctx.waitTicks(200);
			server.runCommand("tp @a 4.0 149.6 -3.4 facing 4.0 151.0 0.5");
			ctx.waitTicks(20);
			ctx.takeScreenshot("armaduras-frente");
			server.runCommand("tp @a 1.5 149.9 -2.2 facing 1.5 151.1 0.5");
			ctx.waitTicks(20);
			ctx.takeScreenshot("armaduras-cerca-1");
			server.runCommand("tp @a 5.5 149.9 -2.2 facing 5.5 151.1 0.5");
			ctx.waitTicks(20);
			ctx.takeScreenshot("armaduras-cerca-2");
			server.runCommand("tp @a 4.0 149.8 4.4 facing 4.0 151.0 0.5");
			ctx.waitTicks(20);
			ctx.takeScreenshot("armaduras-detras");
			server.runCommand("tp @a 7.2 149.4 -1.0 facing 8.5 150.4 0.5");
			ctx.waitTicks(20);
			ctx.takeScreenshot("armaduras-plumas");
			objetos(ctx, sp, server);
		}
	}

	/** Todos los objetos: en el inventario, en marcos, en el suelo y en la mano. */
	private static void objetos(final ClientGameTestContext ctx, final TestSingleplayerContext sp, final TestServerContext server) {
		java.util.List<net.minecraft.world.item.Item> todos = new java.util.ArrayList<>();
		for (net.minecraft.world.item.Item it : net.minecraft.core.registries.BuiltInRegistries.ITEM) {
			if (net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(it).getNamespace().equals("animales")) {
				todos.add(it);
			}
		}
		for (int p = 0; p * 54 < todos.size(); p++) {
			final int pag = p;
			server.runOnServer(s -> {
				net.minecraft.world.SimpleContainer c = new net.minecraft.world.SimpleContainer(54);
				for (int i = 0; i < 54 && pag * 54 + i < todos.size(); i++) {
					c.setItem(i, new net.minecraft.world.item.ItemStack(todos.get(pag * 54 + i)));
				}
				s.getPlayerList().getPlayers().getFirst().openMenu(new net.minecraft.world.SimpleMenuProvider(
					(id, inv, pl) -> net.minecraft.world.inventory.ChestMenu.sixRows(id, inv, c), net.minecraft.network.chat.Component.literal("Objetos")));
			});
			ctx.waitTicks(10);
			ctx.takeScreenshot("inventario-" + p);
			server.runOnServer(s -> s.getPlayerList().getPlayers().getFirst().closeContainer());
			ctx.waitTicks(4);
		}
		server.runCommand("kill @e[type=!player]");
		server.runCommand("fill -2 150 1 18 158 1 minecraft:smooth_stone");
		String[] marcos = { "hacha_castor", "daga_tiburon", "arpon_morsa", "cana_nutria", "escudo_caparazon", "jaula", "prismaticos", "silbato", "collar", "cuaderno", "guante_cetreria", "caca_wombat",
			"bellota", "carne_bisonte", "carne_avestruz", "carne_jabali", "huevo_avestruz", "tortilla_avestruz", "pescado_atun", "pescado_pez_leon", "cubo_pez_payaso", "cubo_koi", "asta_alce", "pinza_cangrejo",
			"leon_spawn_egg", "elefante_spawn_egg", "buho_spawn_egg", "tigre_spawn_egg", "cubo_pez_leon", "piel_tigre", "pluma_pavo_real", "tinta_pulpo", "casco_escamas", "peto_coloso", "botas_plumas", "gelatina_medusa" };
		for (int i = 0; i < marcos.length; i++) {
			server.runCommand(String.format(java.util.Locale.ROOT, "summon item_frame %d %d 0 {Facing:2b,Invisible:1b,Item:{id:\"animales:%s\",count:1}}", 11 - i % 12, 153 - i / 12, marcos[i]));
			server.runCommand(String.format(java.util.Locale.ROOT, "summon item %.2f 150.1 %.2f {NoGravity:1b,PickupDelay:32767,Motion:[0.0,0.0,0.0],Item:{id:\"animales:%s\",count:1}}", 11.5 - i % 12, -4.0 + i / 12 * 1.2, marcos[i]));
		}
		for (int k = 0; k < 3; k++) {
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f 152.4 -2.6 facing %.1f 152.4 1", 2.0 + k * 4, 2.0 + k * 4));
			ctx.waitTicks(16);
			ctx.takeScreenshot("marcos-" + k);
		}
		server.runCommand("tp @a 6 151.6 -7.4 facing 6 150 -3");
		ctx.waitTicks(16);
		ctx.takeScreenshot("suelo");
		server.runCommand("kill @e[type=!player]");
		String[] mano = { "hacha_castor", "daga_tiburon", "arpon_morsa", "cana_nutria", "escudo_caparazon", "jaula", "prismaticos", "silbato", "cuaderno", "cubo_pez_payaso", "leon_spawn_egg", "carne_bisonte", "pescado_atun", "caca_wombat", "asta_alce" };
		for (int i = 0; i < mano.length; i++) {
			server.runCommand(String.format(java.util.Locale.ROOT, "summon armor_stand %.2f %d 0.2 {NoGravity:1b,ShowArms:1b,NoBasePlate:1b,Rotation:[150f,0f],Pose:{RightArm:[-14f,0f,0f],LeftArm:[-14f,0f,0f]},"
				+ "equipment:{mainhand:{id:\"animales:%s\"},offhand:{id:\"animales:%s\"}}}", 11.0 - (i % 8) * 1.4, i < 8 ? 150 : 153, mano[i], mano[i]));
		}
		server.runCommand("tp @a 6.2 151.3 -5.2 facing 6.2 151.3 0");
		ctx.waitTicks(20);
		ctx.takeScreenshot("mano-soportes-0");
		for (int k = 0; k < 4; k++) {
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f %.1f -2.6 facing %.1f %.1f 0", 3.2 + k % 2 * 5.6, 151.0 + k / 2 * 3 - 1.0, 3.2 + k % 2 * 5.6, 151.0 + k / 2 * 3));
			ctx.waitTicks(16);
			ctx.takeScreenshot("mano-soportes-" + (k + 1));
		}
		server.runCommand("kill @e[type=!player]");
		server.runCommand("gamemode creative @a");
		server.runCommand("tp @a 6 150 -4 facing 6 151 1");
		for (String m : mano) {
			server.runCommand("item replace entity @a weapon.mainhand with animales:" + m);
			ctx.waitTicks(26);
			ctx.takeScreenshot("mano-" + m);
		}
	}

	@Override
	public void runTest(final ClientGameTestContext ctx) {
		if ("revision".equals(System.getenv("CAPTURAS_LOTE"))) {
			return;
		}
		if ("armaduras".equals(System.getenv("CAPTURAS_LOTE"))) {
			armaduras(ctx);
			return;
		}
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
				if (est >= 5 && AGUA.contains(OTROS[est - 5][0])) {   // los de agua, en una pecera de cristal
					server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 -3 %d 154 6 minecraft:glass hollow", x - 4, x + 4));
					server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 150 -2 %d 153 5 minecraft:water", x - 3, x + 3));
				}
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
				invocar(server, "animales:" + id, est, nbt);
				server.runCommand(String.format(java.util.Locale.ROOT,
					"summon animales:%s %.2f 150 3.0 {NoAI:1b,Invulnerable:1b,PersistenceRequired:1b,Age:-24000,Rotation:[200f,0f]%s}", id, est * SEP + 0.5 - tam, nbt));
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

			// bloques nuevos (pecera, nasa y comedero) y el aldeano naturalista junto a su pecera
			int bx = -120;
			server.runCommand("tp @a " + bx + " 152 -3");
			ctx.waitTicks(10);
			sp.getConnection().waitForChunksRender();
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 -6 %d 149 6 minecraft:grass_block", bx - 6, bx + 6));
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 150 -6 %d 156 6 minecraft:air", bx - 6, bx + 6));
			server.runCommand(String.format(java.util.Locale.ROOT, "fill %d 149 1 %d 149 3 minecraft:water", bx + 2, bx + 4));
			server.runCommand("setblock " + (bx - 2) + " 150 1 animales:pecera");
			server.runCommand("setblock " + bx + " 150 1 animales:comedero[comida=4]");
			server.runCommand("setblock " + (bx + 3) + " 149 2 animales:nasa[waterlogged=true,peces=3]");
			server.runCommand(String.format(java.util.Locale.ROOT,
				"summon villager %d 150 -1.5 {NoAI:1b,Invulnerable:1b,Rotation:[160f,0f],VillagerData:{profession:\"animales:naturalista\",level:3,type:\"minecraft:plains\"}}", bx - 2));
			ctx.waitTicks(20);
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f 152.2 -5.5 facing %d 150 1", bx + 1.5, bx));
			ctx.waitTicks(30);
			ctx.takeScreenshot("bloques-y-naturalista");
			server.runCommand(String.format(java.util.Locale.ROOT, "tp @a %.1f 151.4 -4.2 facing %d 151.2 -1.5", bx - 1.0, bx - 2));
			ctx.waitTicks(20);
			ctx.takeScreenshot("naturalista-cerca");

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
