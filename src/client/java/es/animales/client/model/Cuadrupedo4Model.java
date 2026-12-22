package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Base de los cuadrúpedos de la cuarta tanda: paso, cabeza que mira, cola y orejas vivas, pastar (especial 0),
 * sentarse y ataque (mordisco o topetazo). Cada animal añade lo suyo en extra().
 */
public class Cuadrupedo4Model extends AnimalModel {
	protected final ModelPart body, head, rf, lf, rh, lh;
	protected final ModelPart neck, tail, jaw, re, le;
	protected float ritmo = 0.8F, amp = 1.0F, cria = 1.4F, colaVida = 0.12F;
	protected boolean topetazo = false, pasta = true;

	public Cuadrupedo4Model(final ModelPart root) {
		super(root);
		body = p("body"); tail = op("body", "tail");
		neck = op("neck");
		head = neck != null ? p("neck", "head") : p("head");
		jaw = neck != null ? op("neck", "head", "jaw") : op("head", "jaw");
		re = neck != null ? op("neck", "head", "right_ear") : op("head", "right_ear");
		le = neck != null ? op("neck", "head", "left_ear") : op("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	protected ModelPart cab(final String... r) {
		String[] ruta = new String[r.length + (neck != null ? 2 : 1)];
		int k = 0;
		if (neck != null) ruta[k++] = "neck";
		ruta[k++] = "head";
		System.arraycopy(r, 0, ruta, k, r.length);
		return op(ruta);
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, cria);
		if (neck != null) {
			neck.yRot += Mth.clamp(s.yRot, -40, 40) * Mth.DEG_TO_RAD * 0.5F;
			neck.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD * 0.5F;
			mirar(head, s, 15, 25);
		} else {
			mirar(head, s, 25, 45);
		}
		andar(pos, vel, this.paso != null ? 1.0F : amp, ritmo, rf, lf, rh, lh);
		float antiguo = this.paso != null ? 0F : vel;   // el andar nuevo ya mueve cuerpo y cola
		body.zRot += Mth.cos(pos * ritmo) * 0.03F * antiguo;
		if (tail != null) {
			tail.yRot += Mth.sin(t * 0.11F) * colaVida + Mth.cos(pos * ritmo) * 0.2F * antiguo;
			tail.xRot += Mth.sin(t * 0.07F) * 0.05F;
		}
		if (re != null && le != null) {   // tics de orejas
			re.zRot -= Mth.sin(t * 0.06F) > 0.96F ? 0.35F : 0;
			le.zRot += Mth.sin(t * 0.08F + 2) > 0.96F ? 0.35F : 0;
		}
		if (pasta) {
			float g = progreso(s.especial[0], t, 60);
			if (g >= 0) {   // pastar: cabeza al suelo masticando
				float e = entrada(g);
				ModelPart baja = neck != null ? neck : head;
				baja.xRot += 1.0F * e;
				head.xRot += (0.3F + Mth.sin(t * 0.9F) * 0.08F) * e;
				if (jaw != null) jaw.xRot += Math.max(0, Mth.sin(t * 0.9F)) * 0.25F * e;
			}
		}
		if (s.sentado) {
			body.y += 3F; body.xRot -= 0.25F;
			rh.xRot -= 1.4F; lh.xRot -= 1.4F; rh.y += 3F; lh.y += 3F; rh.z -= 2F; lh.z -= 2F;
			rf.y += 1F; lf.y += 1F; head.y += 2F;
			if (neck != null) neck.y += 3F;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			if (topetazo) {
				(neck != null ? neck : head).xRot += 0.8F * c; body.xRot += 0.1F * c;
			} else {
				head.xRot -= 0.3F * c;
				if (jaw != null) jaw.xRot += 0.7F * c;
				rf.xRot -= 0.6F * c;
			}
		}
		this.extra(s, t);
	}

	protected void extra(final AnimalRenderState s, final float t) {}
}
