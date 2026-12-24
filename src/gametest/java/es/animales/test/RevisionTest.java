package es.animales.test;

import es.animales.entity.AnimalBase;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.phys.AABB;

/** Revisión total dentro del juego (lote "revision"): cada animal en reposo (3 vistas) y en cada una de sus acciones, más medidas de altura sobre el suelo. */
@SuppressWarnings("UnstableApiUsage")
public class RevisionTest implements FabricClientGameTest {
	private static final int ALTO_SUELO = 150;
	private static final List<String> NADADORES = List.of("cebra", "lince", "jaguar", "oso_pardo", "elefante", "gorila", "cocodrilo",
		"ciervo", "avestruz", "lobo_artico", "jirafa", "tigre", "lemur", "leon", "mapache", "nu", "hipopotamo", "pavo_real");

	@Override
	public void runTest(final ClientGameTestContext ctx) {
		if (!"revision".equals(System.getenv("CAPTURAS_LOTE"))) {
			return;
		}
		String solo = System.getenv("REVISION_SOLO");
		if ("1".equals(System.getenv("REVISION_AVES"))) {
			solo = "cabra_montes,colibri,condor,guacharo,martin_pescador,murcielago_herradura,murcielago_orejudo,murcielago_pescador,murcielago_vampiro,orangutan,salangana,tucan,aguila,buho";
		}
		if ("1".equals(System.getenv("REVISION_NADO"))) {   // solo los que nadan sin ser acuáticos, metidos en un estanque
			solo = String.join(",", NADADORES);
		}
		List<String> ids = new ArrayList<>();
		for (EntityType<?> t : BuiltInRegistries.ENTITY_TYPE) {
			var clave = BuiltInRegistries.ENTITY_TYPE.getKey(t);
			if (clave.getNamespace().equals("animales") && t.getCategory() != MobCategory.MISC) {
				ids.add(clave.getPath());
			}
		}
		java.util.Collections.sort(ids);
		System.out.println("REVISION total " + ids.size());
		try (TestSingleplayerContext sp = ctx.worldBuilder().create()) {
			TestServerContext server = sp.getServer();
			server.runCommand("gamerule send_command_feedback false");
			server.runCommand("gamerule show_advancement_messages false");
			server.runCommand("time set 6000");
			server.runCommand("weather clear");
			server.runCommand("gamemode spectator @a");
			server.runCommand("tp @a 0 152 0");
			ctx.waitTicks(10);
			sp.getConnection().waitForChunksRender();
			server.runCommand("fill -24 149 -24 24 149 24 minecraft:grass_block");
			server.runCommand("fill -24 150 -24 24 170 24 minecraft:air");
			ctx.waitTicks(40);
			for (String id : ids) {
				if (solo != null && !solo.isEmpty() && !java.util.Arrays.asList(solo.split(",")).contains(id)) {
					continue;
				}
				try {
					revisar(ctx, sp, server, id);
				} catch (RuntimeException e) {
					System.out.println("REVISION fallo " + id + ": " + e);
				}
			}
		}
	}

	private static Mob buscar(final TestServerContext server, final Mob[] caja) {
		server.runOnServer(s -> {
			List<Mob> l = s.overworld().getEntitiesOfClass(Mob.class, new AABB(-20, 140, -20, 20, 175, 20), e -> true);
			caja[0] = l.isEmpty() ? null : l.getFirst();
		});
		return caja[0];
	}

	private static void camara(final TestServerContext server, final double w, final double h, final double ang, final double dist, final double alto, final double objetivo) {
		double ca = Math.cos(Math.toRadians(ang)), sa = Math.sin(Math.toRadians(ang));
		server.runCommand(String.format(Locale.ROOT, "tp @a %.2f %.2f %.2f facing 0.5 %.2f 0.5", 0.5 + sa * dist, ALTO_SUELO + alto - 1.62, 0.5 - ca * dist, ALTO_SUELO + objetivo - 1.62));
	}

	private void revisar(final ClientGameTestContext ctx, final TestSingleplayerContext sp, final TestServerContext server, final String id) {
		EntityType<?> tipo = BuiltInRegistries.ENTITY_TYPE.getValue(net.minecraft.resources.Identifier.parse("animales:" + id));
		double w = tipo.getWidth(), h = tipo.getHeight();
		boolean agua = tipo.getCategory() == MobCategory.WATER_CREATURE || tipo.getCategory() == MobCategory.WATER_AMBIENT || tipo.getCategory() == MobCategory.UNDERGROUND_WATER_CREATURE;
		double tam = Math.max(w, h);
		if ("1".equals(System.getenv("REVISION_NADO"))) {
			agua = true;
		}
		server.runCommand("kill @e[type=!player]");
		for (int by = 150; by < 176; by += 7) {
			server.runCommand("fill -30 " + by + " -30 30 " + (by + 6) + " 30 minecraft:air");
		}
		server.runCommand("fill -30 149 -30 30 149 30 minecraft:grass_block");   // el estanque del anterior se come el suelo
		double y = ALTO_SUELO;
		if (agua) {
			int r = (int) Math.ceil(tam * 3) + 4;
			server.runCommand(String.format(Locale.ROOT, "fill %d 149 %d %d 160 %d minecraft:water", -r, -r, r, r));
			y = ALTO_SUELO + Math.min(8, tam + 1);
		}
		server.runCommand(String.format(Locale.ROOT, "summon animales:%s 0.5 %.2f 0.5 {NoAI:1b,Invulnerable:1b,PersistenceRequired:1b,Rotation:[180f,0f]}", id, y));
		ctx.waitTicks(50);
		Mob[] caja = new Mob[1];
		Mob m = buscar(server, caja);
		if (m == null) {
			System.out.println("REVISION no-aparece " + id);
			return;
		}
		final double[] yy = new double[1];
		server.runOnServer(s -> yy[0] = caja[0].getY());
		if (!agua || caja[0] instanceof es.animales.entity.FondoBase) {
			server.runOnServer(s -> caja[0].setOnGround(true));   // sin IA no se actualiza solo: así se ve posado de verdad
			ctx.waitTicks(5);
		}
		System.out.printf(Locale.ROOT, "REVISION medida %s ancho=%.2f alto=%.2f y=%.3f agua=%s%n", id, w, h, yy[0], agua);
		double d = tam * 1.9 + 0.9;
		double al = agua ? Math.min(8, tam + 1) + h * 0.5 : h * 0.55 + 0.2;
		final double objetivo = agua ? (y - ALTO_SUELO) + h * 0.5 : h * 0.5;
		if (agua) {
			al = objetivo;
		}
		camara(server, w, h, 35, d, al, objetivo);
		ctx.waitTicks(8);
		ctx.takeScreenshot(id + "-0a-frente");
		camara(server, w, h, 100, d, al, objetivo);
		ctx.waitTicks(6);
		ctx.takeScreenshot(id + "-0b-lado");
		camara(server, w, h, 215, d, al + 0.3, objetivo);
		ctx.waitTicks(6);
		ctx.takeScreenshot(id + "-0c-atras");
		camara(server, w, h, 35, d, al, objetivo);
		if (m instanceof es.animales.entity.Erizo) {
			erizo(ctx, server, caja, id);
			return;
		}
		int maxAcc = 0;
		for (java.lang.reflect.Field f : m.getClass().getDeclaredFields()) {
			if (f.getType() == int.class && java.lang.reflect.Modifier.isStatic(f.getModifiers()) && java.lang.reflect.Modifier.isFinal(f.getModifiers())
					&& !f.getName().startsWith("ESP_") && f.getName().equals(f.getName().toUpperCase(Locale.ROOT))) {
				try {
					int v = f.getInt(null);
					if (v >= 1 && v <= 12) {
						maxAcc = Math.max(maxAcc, v);
					}
				} catch (IllegalAccessException e) {
					// se ignora
				}
			}
		}
		System.out.println("REVISION acciones " + id + " " + maxAcc);
		for (int k = 1; k <= maxAcc; k++) {
			final int kk = k;
			final int[] puesta = new int[1];
			server.runOnServer(s -> {
				if (caja[0] instanceof AnimalBase a) {
					a.empezarAccion(kk, 400);
					puesta[0] = a.accion();
				}
			});
			if (puesta[0] != k) {
				break;
			}
			ctx.waitTicks(id.equals("calao") && k == 3 ? 18 : 38);
			ctx.takeScreenshot(id + "-a" + k);
			server.runOnServer(s -> {
				if (caja[0] instanceof AnimalBase a) {
					a.empezarAccion(0, 0);
				}
			});
			ctx.waitTicks(4);
		}
		estados(ctx, server, caja, id);
		if ("1".equals(System.getenv("REVISION_AVES"))) {   // además: animaciones especiales, ataque y cría
			for (int k = 0; k < 4; k++) {
				final int kk = k;
				ctx.waitTicks(16);
				server.runOnServer(s -> {
					if (caja[0] instanceof AnimalBase a) {
						if (kk == 3) {
							a.level().broadcastEntityEvent(a, (byte) 4);
						} else {
							a.animacionEspecial(kk);
						}
					}
				});
				ctx.waitTicks(kk == 3 ? 6 : 14);
				ctx.takeScreenshot(id + (kk == 3 ? "-ataque" : "-e" + kk));
				ctx.waitTicks(kk == 3 ? 10 : 60);
			}
			server.runOnServer(s -> {
				if (caja[0] instanceof net.minecraft.world.entity.AgeableMob a) {
					a.setBaby(true);
				}
			});
			ctx.waitTicks(12);
			ctx.takeScreenshot(id + "-cria");
		}
		server.runOnServer(s -> {
			if (caja[0] != null) {
				System.out.printf(Locale.ROOT, "REVISION fin %s y=%.3f%n", id, caja[0].getY());
			}
		});
	}

	/** El erizo va por libre: sus cuatro cosas, la bola, dormido, sentado y la cría. */
	private static void erizo(final ClientGameTestContext ctx, final TestServerContext server, final Mob[] caja, final String id) {
		es.animales.entity.Erizo e = (es.animales.entity.Erizo) caja[0];
		es.animales.entity.Erizo.Accion[] todas = es.animales.entity.Erizo.Accion.values();
		for (int k = 1; k < todas.length; k++) {
			final int kk = k;
			server.runOnServer(s -> e.empezar(todas[kk], 400));
			ctx.waitTicks(28);
			ctx.takeScreenshot(id + (k == 5 ? "-v2" : "-a" + k));
			server.runOnServer(s -> e.terminarAccion());
			ctx.waitTicks(12);
		}
		server.runOnServer(s -> e.hacerseBola());
		ctx.waitTicks(4);
		ctx.takeScreenshot(id + "-v1a");
		ctx.waitTicks(16);
		ctx.takeScreenshot(id + "-v1b");
		ctx.waitTicks(60);
		server.runOnServer(s -> e.setInSittingPose(true));
		ctx.waitTicks(40);
		ctx.takeScreenshot(id + "-a5");
		server.runOnServer(s -> {
			e.setInSittingPose(false);
			e.setBaby(true);
		});
		ctx.waitTicks(12);
		ctx.takeScreenshot(id + "-cria");
	}

	/** Los estados propios que no son acciones: volar, colgarse, enroscarse, alzarse... (sin IA hay que ponerlos a mano). */
	private static final java.util.Set<String> NUEVOS = java.util.Set.of("buey_almizclero", "facoquero", "manul", "gineta", "orix", "tarsio", "lagarto_gorguera", "tortuga_caiman", "picozapato", "correcaminos", "cangrejo_ermitano", "tiburon_martillo", "mantis", "caracol_gigante", "chinchilla", "jerbo", "aye_aye", "fosa", "saiga", "binturong", "caballito_mar", "bogavante", "kudu", "dik_dik", "mono_narigudo", "titi_emperador", "marta", "liron", "tamandua", "musarana_elefante", "ciervo_almizclero", "emu", "kakapo", "basilisco", "gavial", "dragon_volador", "morena", "nutria_marina", "cangrejo_herradura", "estrella_mar", "insecto_palo", "salamandra_fuego", "tuatara");
	private static final java.util.Set<String> CON_V2 = java.util.Set.of("gineta", "tarsio", "fosa");

	private static void estados(final ClientGameTestContext ctx, final TestServerContext server, final Mob[] caja, final String id) {
		final boolean[] hay = new boolean[2];
		server.runOnServer(s -> {
			for (String campo : new String[] {"cascabel", "aprieta", "alzada", "bola"}) {
				try {
					java.lang.reflect.Field f = caja[0].getClass().getDeclaredField(campo);
					f.setAccessible(true);
					f.setInt(caja[0], 60);
					hay[0] = true;
				} catch (ReflectiveOperationException e) {
					// este animal no lo tiene
				}
			}
			if (caja[0] instanceof es.animales.entity.Escorpion e) {
				e.enterrarse(true);
				hay[0] = true;
			}
			if (NUEVOS.contains(id)) {   // los estados propios, uno detrás de otro
				((AnimalBase) caja[0]).forzarValor(CON_V2.contains(id) ? 2 : 1);
				if (caja[0] instanceof es.animales.entity.EstrellaMar e) {
					e.soltarBrazo(s.overworld());
				}
				hay[0] = true;
			}
			if (!hay[0] && !caja[0].isInWater()) {
				caja[0].setNoGravity(true);
				caja[0].setOnGround(false);
				hay[0] = true;
			}
			hay[1] = caja[0] instanceof es.animales.entity.MurcielagoBase;
		});
		if (hay[0]) {
			ctx.waitTicks(24);
			ctx.takeScreenshot(id + "-v1a");
			ctx.waitTicks(3);
			ctx.takeScreenshot(id + "-v1b");
			ctx.waitTicks(40);
			ctx.takeScreenshot(id + "-v1c");
		}
		if (id.equals("tarsio") || id.equals("pajaro_carpintero") || id.equals("fosa") || id.equals("caracol_gigante") || id.equals("mantis") || id.equals("binturong") || id.equals("lechuza") || id.equals("abubilla") || id.equals("mono_narigudo") || id.equals("titi_emperador") || id.equals("marta") || id.equals("tamandua") || id.equals("ardilla") || id.equals("urraca") || id.equals("kakapo") || id.equals("garza_real") || id.equals("dragon_volador") || id.equals("gavial") || id.equals("luciernaga") || id.equals("hormiga_cortahojas") || id.equals("escarabajo_pelotero") || id.equals("cachalote") || id.equals("tiburon_ballena") || id.equals("rape_abisal")) {
			server.runOnServer(s -> {
				caja[0].setNoGravity(false);
				caja[0].setOnGround(true);
				((AnimalBase) caja[0]).forzarValor(id.equals("tarsio") ? 1 : id.equals("fosa") ? 3 : 2);
			});
			ctx.waitTicks(34);
			ctx.takeScreenshot(id + "-v2");
		}
		server.runOnServer(s -> {
			if (caja[0] instanceof AnimalBase a) {
				a.forzarValor(0);
			}
		});
		if (hay[1]) {
			server.runOnServer(s -> ((es.animales.entity.MurcielagoBase) caja[0]).colgar(true));
			ctx.waitTicks(34);
			ctx.takeScreenshot(id + "-v2");
			server.runOnServer(s -> ((es.animales.entity.MurcielagoBase) caja[0]).colgar(false));
		}
		server.runOnServer(s -> caja[0].setOnGround(true));
	}
}
