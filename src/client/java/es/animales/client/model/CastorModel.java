package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Castor: andar a saltitos, nada con la cola de timón, roe con la cabeza y da coletazos. */
public class CastorModel extends AnimalModel {
	private final ModelPart body, tail, head, rf, lf, rh, lh;

	public CastorModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float dormido = s.valor[1], nado = s.valor[2];
		cabezaCria(head, s, 1.4F);
		andar(pos, vel * (1 - nado), 0.9F, 1.1F, rf, lf, rh, lh);
		body.xRot += Mth.sin(pos * 1.1F) * 0.06F * vel;
		mirar(head, s, 25, 35);
		tail.xRot += Mth.sin(t * 0.1F) * 0.05F;
		// nadando: patas traseras remando, delanteras pegadas, cola ondulando
		if (nado > 0) {
			rh.xRot += Mth.sin(t * 0.6F) * 0.9F * nado; lh.xRot -= Mth.sin(t * 0.6F) * 0.9F * nado;
			rf.xRot += 1.2F * nado; lf.xRot += 1.2F * nado;
			tail.xRot += Mth.sin(t * 0.3F) * 0.25F * nado;
			head.xRot -= 0.3F * nado;
		}
		// dormido: hecho una bola, cabeza escondida y cola por encima
		if (dormido > 0) {
			head.xRot += 0.9F * dormido; head.y += 2.5F * dormido; head.z += 1.5F * dormido;
			body.y += 1.5F * dormido;
			tail.xRot -= 1.4F * dormido; tail.yRot += 0.5F * dormido;
			rf.xRot -= 1.4F * dormido; lf.xRot -= 1.4F * dormido; rf.y += 1.5F * dormido; lf.y += 1.5F * dormido;
		}
		float c = progreso(s.especial[es.animales.entity.Castor.ESP_COLETAZO], t, 20);
		if (c >= 0) {
			float k = Mth.sin(c * Mth.PI * 2);
			tail.xRot -= 1.2F * Math.max(0, k) - 0.6F * Math.min(0, k);
		}
		float r = progreso(s.especial[es.animales.entity.Castor.ESP_ROER], t, 12);
		if (r >= 0) {
			head.xRot += Mth.sin(t * 2.2F) * 0.2F + 0.2F;
			head.zRot += Mth.sin(t * 1.1F) * 0.15F;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			head.z -= 1.5F * campana(a); head.xRot += 0.3F * campana(a);
		}
	}
}
