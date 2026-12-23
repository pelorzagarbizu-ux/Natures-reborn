package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Animal con todos sus movimientos por fotogramas clave ({@link Movimientos}) y andares con rodilla ({@link Paso}).
 * Nombres: Ak la acción propia k, Ek la animación especial k, Gk el gesto común k, Vk el estado propio k, y REPOSO, NADAR, ATAQUE, ACECHO, SENTADO y
 * AGRESIVO. Cada animal solo añade lo suyo en {@link #extra}.
 */
public abstract class AnimadoModel extends AnimalModel {
	protected final ModelPart body, cuello, head, rf, lf, rh, lh;
	private final Movimientos movs;
	/** Cuánto le queda libre la cabeza para mirar (0 si un movimiento la necesita entera). */
	protected float libre;
	protected float cria = 1.4F, miraArriba = 25F, miraLado = 45F;
	/** Los estados Vk se ven también andando (si no, solo parado). */
	protected boolean estadoAndando = true;
	private static final int N_GESTOS = 9;

	protected AnimadoModel(final ModelPart root, final String id) {
		super(root);
		this.vidaComun = false;
		this.body = p("body");
		ModelPart c = op("neck");
		this.cuello = c != null ? c : op("body", "neck");
		ModelPart h = op("head");
		h = h != null ? h : op("neck", "head");
		h = h != null ? h : op("neck", "neck_up", "head");
		this.head = h != null ? h : op("body", "neck", "neck_upper", "head");
		this.rf = op("right_front_leg"); this.lf = op("left_front_leg");   // las aves no tienen
		this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
		this.movs = Movimientos.de(id, root);
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		cabezaCria(this.head, s, this.cria);
		if (this.antes(s)) {
			return;
		}
		if (this.movs != null) {
			this.mover(s);
		}
		float l = this.libre;
		float arriba = Mth.clamp(s.xRot, -this.miraArriba, this.miraArriba) * Mth.DEG_TO_RAD * l;
		float lado = Mth.clamp(s.yRot, -this.miraLado, this.miraLado) * Mth.DEG_TO_RAD * l;
		if (this.cuello != null) {   // el cuello pone la mitad del giro
			this.cuello.xRot += arriba * 0.4F;
			this.cuello.yRot += lado * 0.5F;
			this.head.xRot += arriba * 0.6F;
			this.head.yRot += lado * 0.5F;
		} else {
			this.head.xRot += arriba;
			this.head.yRot += lado;
		}
		if (!s.nadando) {
			andar(s.walkAnimationPos, s.walkAnimationSpeed, 1F - 0.45F * s.valor[0], 1F, this.rf, this.lf, this.rh, this.lh);
		}
		this.extra(s);
	}

	private void mover(final AnimalRenderState s) {
		float t = s.ageInTicks, sem = (s.semilla * 0.618034F) % 1F;
		float quieto = s.nadando ? 0F : 1F - Paso.suave(s.walkAnimationSpeed * 5F);
		float ocupado = 0F;   // cuánto manda un movimiento de cuerpo entero

		if (s.nadando) {
			float otro = 0F;   // si tiene un estado propio en el agua (la nutria boca arriba), ese manda
			for (int i = 1; i < s.valor.length; i++) {
				otro = this.movs.get("V" + i) != null ? Math.max(otro, s.valor[i]) : otro;
			}
			this.movs.poner("NADAR", t + sem * 20F, 1F - otro);
		}
		if (s.sentado && this.movs.get("SENTADO") != null) {
			Movimientos.Mov m = this.movs.get("SENTADO");
			m.poner(m.bucle + (t + sem * 160F) % (m.dura - m.bucle), 1F);
			ocupado = 0.4F;
			quieto = 0F;
		}
		for (int i = 0; i < s.especial.length; i++) {
			if (!s.especial[i].isStarted()) {
				continue;
			}
			Movimientos.Mov m = this.movs.get("E" + i);
			if (m == null) {
				continue;
			}
			float x = s.especial[i].getTimeInMillis(t) / 50F;
			float fin = m.total > 0 ? m.total : m.dura;
			if (x < fin) {
				float w = m.total > 0 ? 1F - Paso.suave((x - (fin - 22F)) / 20F) : 1F;
				m.poner(x, w);
				ocupado = Math.max(ocupado, w * Paso.suave(Math.min(x, fin - x) / 6F));
			}
		}
		if (s.accion != 0) {   // al empezar manda del todo (el propio movimiento arranca de pie); al acabar se desvanece
			float w = s.accionViva ? 1F : s.pesoAccion;
			this.movs.poner("A" + s.accion, s.edadAccion, w);
			ocupado = Math.max(ocupado, s.accionViva ? Paso.suave(s.edadAccion / 8F) : w);
		}
		if (s.valor[0] > 0F) {
			this.movs.poner("ACECHO", t, s.valor[0]);
		}
		for (int i = s.valor.length - 1; i > 0; i--) {   // estados propios: agotado, erguido, con algo en la boca...
			if (s.valor[i] > 0F && this.movs.get("V" + i) != null) {
				float w = s.valor[i] * (this.estadoAndando ? 1F : quieto) * (1F - ocupado);
				this.movs.poner("V" + i, t, w);
				ocupado = Math.max(ocupado, w * (this.estadoAndando ? 0.6F : 1F));
			}
		}
		if (s.agresivo && ocupado < 0.5F) {
			this.movs.poner("AGRESIVO", t, 1F);
			quieto *= 0.3F;
		}
		if (s.ataque.isStarted()) {
			Movimientos.Mov m = this.movs.get("ATAQUE");
			float x = s.ataque.getTimeInMillis(t) / 50F;
			if (m != null && x < m.dura) {
				m.poner(x, 1F);
				quieto = 0F;
			}
		}
		quieto *= 1F - ocupado;
		this.movs.poner("REPOSO", t + sem * 160F, quieto * (1F - s.valor[0]));
		this.libre = 1F - ocupado;
		this.gesto(s, t, sem, quieto);

		this.body.yScale *= 1F + Mth.sin(t * 0.09F + sem * 6.28F) * 0.01F;   // el pecho se hincha al respirar
		if (s.golpe > 0) {
			float g = s.golpe * s.golpe;
			this.head.xRot -= 0.25F * g;
			this.head.zRot += (sem > 0.5F ? 0.25F : -0.25F) * g;
			this.body.zRot += Mth.sin(t * 2.2F) * 0.05F * g;
		}
	}

	/** Gestos en reposo: cada animal lleva su propio reloj y orden. */
	private void gesto(final AnimalRenderState s, final float t, final float sem, final float quieto) {
		if (quieto <= 0F || s.accion != 0 || s.sentado || s.agresivo || !s.enSuelo || s.isBaby && sem < 0.3F) {
			return;
		}
		float periodo = 170F + sem * 90F, reloj = t + s.semilla * 53F;
		int tanda = Mth.floor(reloj / periodo);
		int g = Math.floorMod(tanda * 7 + s.semilla * 3, N_GESTOS + 4);   // de vez en cuando, ninguno
		Movimientos.Mov m = g < N_GESTOS ? this.movs.get("G" + g) : null;
		float x = reloj - tanda * periodo;
		if (m != null && x < m.dura) {
			m.poner(x, quieto);
			this.libre *= 1F - 0.7F * quieto * Paso.suave(Math.min(x, m.dura - x) / 10F);
		}
	}

	/** Para posturas que lo sustituyen todo: si devuelve true no se hace nada más. */
	protected boolean antes(final AnimalRenderState s) { return false; }

	/** Lo propio de cada animal, encima de lo demás. */
	protected void extra(final AnimalRenderState s) {}
}
