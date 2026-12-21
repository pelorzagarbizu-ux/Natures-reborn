package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Cocodrilo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cocodrilo: anda reptando con la cola serpenteando, espera hundido con la boca entreabierta y da el giro mortal. */
public class CocodriloModel extends AnimalModel {
	private final ModelPart body, tail, tail2, tail3, head, jaw, rf, lf, rh, lh;

	public CocodriloModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); tail2 = p("body", "tail", "tail2"); tail3 = p("body", "tail", "tail2", "tail3");
		head = p("head"); jaw = p("head", "jaw");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float acecho = s.valor[1], boca = s.valor[2];
		cabezaCria(head, s, 1.3F);
		float w = Mth.cos(pos * 0.8F) * 0.6F * vel;
		rf.yRot += w; lh.yRot += w; lf.yRot += w; rh.yRot += w;
		body.yRot += Mth.sin(pos * 0.8F) * 0.1F * vel;
		float ond = 0.15F + 0.25F * vel;
		tail.yRot += Mth.sin(t * 0.15F + pos * 0.8F) * ond; tail2.yRot += Mth.sin(t * 0.15F + pos * 0.8F - 1) * ond;
		tail3.yRot += Mth.sin(t * 0.15F + pos * 0.8F - 2) * ond;
		mirar(head, s, 10, 25);
		jaw.xRot += 0.1F * acecho + 0.8F * boca + Math.max(0, Mth.sin(t * 0.03F)) * 0.15F;
		if (acecho > 0) {   // hundido: solo asoman ojos y lomo
			body.y += 1.5F * acecho; head.y += 1.5F * acecho;
		}
		float g = progreso(s.especial[es.animales.entity.Cocodrilo.ESP_GIRO], t, 20);
		if (g >= 0) {
			float k = g * Mth.TWO_PI;
			body.zRot += k; head.zRot += k;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float c = campana(a);
			jaw.xRot += 1.0F * (1 - c); head.z -= 2F * c; head.yRot += Mth.sin(a * 12) * 0.2F;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Cocodrilo.ABRIR_BOCA -> {
				jaw.xRot += (0.42F + 0.05F * Mth.sin(t * 0.5F)) * e;
				head.xRot += (-0.1F) * e;
				body.y += (0F) * e;
			}
			case Cocodrilo.CHASQUEAR -> {
				jaw.xRot += (0.28F + 0.28F * Mth.sin(t * 2.6F)) * e;
				head.xRot += (-0.1F + 0.1F * Mth.sin(t * 2.6F)) * e;
			}
			case Cocodrilo.OLFATEAR -> {
				head.xRot += (-0.28F + 0.05F * Mth.sin(t * 1F)) * e;
				head.yRot += (0.45F * Mth.sin(t * 0.6F)) * e;
				body.yRot += (0.05F * Mth.sin(t * 0.6F)) * e;
			}
			case Cocodrilo.BARRER_COLA -> {
				tail.yRot += (0.55F * Mth.sin(t * 1.1F)) * e;
				tail2.yRot += (0.7F * Mth.sin(t * 1.1F + -1F)) * e;
				tail3.yRot += (0.8F * Mth.sin(t * 1.1F + -2F)) * e;
				body.yRot += (0.08F * Mth.sin(t * 1.1F)) * e;
			}
			case Cocodrilo.ALERTA -> {
				body.y += (-2F) * e;
				head.xRot += (-0.3F) * e;
				jaw.xRot += (0.15F) * e;
				tail.xRot += (-0.1F) * e;
			}
			default -> {}
		}
	}
}
