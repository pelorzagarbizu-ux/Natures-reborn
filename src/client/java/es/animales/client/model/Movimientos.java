package es.animales.client.model;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Reproduce los movimientos por fotogramas clave que genera tools/gen/movimientos.py (assets/animales/animaciones). Cada
 * movimiento guarda, para cada pieza, cuánto se desplaza y gira respecto a su postura en reposo; entre fotogramas se pasa
 * con curvas suaves y todo se suma con un peso, así un movimiento puede fundirse con otro.
 */
final class Movimientos {
	private record Canal(String pieza, int eje, short[] v) {}
	private record Datos(int dura, int bucle, int total, int paso, Canal[] canales) {}
	private record Pista(ModelPart parte, int eje, float[] v) {}

	/** Un movimiento ya enganchado a las piezas de un modelo. */
	static final class Mov {
		final int dura, bucle, total;
		private final int paso;
		private final Pista[] pistas;

		private Mov(final Datos d, final Pista[] pistas) {
			this.dura = d.dura; this.bucle = d.bucle; this.total = d.total; this.paso = d.paso; this.pistas = pistas;
		}

		/** Suma al modelo la postura del tick t (los movimientos con bucle siguen dando vueltas). */
		void poner(final float t, final float peso) {
			if (peso <= 0.001F) {
				return;
			}
			float x = Math.max(0F, t);
			if (x > this.dura) {
				x = this.bucle < 0 ? this.dura : this.bucle + (x - this.bucle) % (this.dura - this.bucle);
			}
			float k = x / this.paso;
			int i = (int) k;
			float u = k - i;
			for (Pista p : this.pistas) {
				float[] v = p.v;
				int n = v.length - 1;
				float a = v[Math.max(0, Math.min(n, i - 1))], b = v[Math.min(n, i)], c = v[Math.min(n, i + 1)], d = v[Math.min(n, i + 2)];
				float q = (b + 0.5F * u * (c - a + u * (2F * a - 5F * b + 4F * c - d + u * (3F * (b - c) + d - a)))) * peso;
				switch (p.eje) {
					case 0 -> p.parte.x += q;
					case 1 -> p.parte.y += q;
					case 2 -> p.parte.z += q;
					case 3 -> p.parte.xRot += q;
					case 4 -> p.parte.yRot += q;
					default -> p.parte.zRot += q;
				}
			}
		}
	}

	private static final Map<String, Map<String, Datos>> CACHE = new ConcurrentHashMap<>();
	private final Map<String, Mov> movs = new HashMap<>();

	private Movimientos() {}

	/** Los movimientos de ese animal, enganchados a su modelo; null si no tiene archivo. */
	static Movimientos de(final String id, final ModelPart raiz) {
		Map<String, Datos> datos = CACHE.computeIfAbsent(id, Movimientos::leer);
		if (datos.isEmpty()) {
			return null;
		}
		Movimientos m = new Movimientos();
		datos.forEach((nombre, d) -> {
			java.util.List<Pista> ps = new java.util.ArrayList<>();
			for (Canal c : d.canales) {
				ModelPart parte = raiz;
				for (String n : c.pieza.split("/")) {
					parte = parte != null && parte.hasChild(n) ? parte.getChild(n) : null;
				}
				if (parte != null) {
					float[] v = new float[c.v.length];
					for (int i = 0; i < v.length; i++) {
						v[i] = c.v[i] / (c.eje < 3 ? 512F : 4096F);
					}
					ps.add(new Pista(parte, c.eje, v));
				}
			}
			m.movs.put(nombre, new Mov(d, ps.toArray(Pista[]::new)));
		});
		return m;
	}

	Mov get(final String nombre) {
		return this.movs.get(nombre);
	}

	/** Si existe, suma ese movimiento. */
	void poner(final String nombre, final float t, final float peso) {
		Mov m = this.movs.get(nombre);
		if (m != null) {
			m.poner(t, Mth.clamp(peso, 0F, 1F));
		}
	}

	private static Map<String, Datos> leer(final String id) {
		Map<String, Datos> out = new HashMap<>();
		try (InputStream in = Movimientos.class.getResourceAsStream("/assets/animales/animaciones/" + id + ".bin")) {
			if (in == null) {
				return out;
			}
			DataInputStream d = new DataInputStream(new java.io.BufferedInputStream(in));
			int n = d.readUnsignedShort();
			for (int i = 0; i < n; i++) {
				String nombre = d.readUTF();
				int dura = d.readShort(), bucle = d.readShort(), total = d.readShort(), paso = d.readUnsignedByte();
				int muestras = d.readUnsignedShort(), canales = d.readUnsignedShort();
				Canal[] cs = new Canal[canales];
				for (int c = 0; c < canales; c++) {
					String pieza = d.readUTF();
					int eje = d.readUnsignedByte();
					short[] v = new short[muestras];
					for (int k = 0; k < muestras; k++) {
						v[k] = d.readShort();
					}
					cs[c] = new Canal(pieza, eje, v);
				}
				out.put(nombre, new Datos(dura, bucle, total, paso, cs));
			}
		} catch (IOException e) {
			throw new java.io.UncheckedIOException("Animaciones de " + id, e);
		}
		return out;
	}
}
