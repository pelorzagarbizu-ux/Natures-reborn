package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Escorpión: ocho patas en ondas, pinzas que se abren y cierran, cola que pica y se entierra en la arena. */
public class EscorpionModel extends AnimalModel {
	private final ModelPart body, tail, tail2, tail3, tail4, stinger, rc, lc, rp, lp;
	private final ModelPart[] patas = new ModelPart[8];

	public EscorpionModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); tail2 = p("body", "tail", "tail2"); tail3 = p("body", "tail", "tail2", "tail3");
		tail4 = p("body", "tail", "tail2", "tail3", "tail4"); stinger = p("body", "tail", "tail2", "tail3", "tail4", "stinger");
		rc = p("body", "right_claw"); lc = p("body", "left_claw"); rp = p("body", "right_claw", "right_pincer"); lp = p("body", "left_claw", "left_pincer");
		for (int k = 0; k < 4; k++) {
			patas[k * 2] = p("body", "right_leg" + k);
			patas[k * 2 + 1] = p("body", "left_leg" + k);
		}
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float ent = s.valor[1], alerta = s.valor[2];
		for (int k = 0; k < 4; k++) {
			float f = Mth.cos(pos * 1.6F + k * 1.4F) * 0.4F * vel;
			patas[k * 2].yRot += f; patas[k * 2 + 1].yRot += f;
			patas[k * 2].zRot += Math.max(0, Mth.sin(pos * 1.6F + k * 1.4F)) * 0.3F * vel;
			patas[k * 2 + 1].zRot -= Math.max(0, -Mth.sin(pos * 1.6F + k * 1.4F)) * 0.3F * vel;
		}
		// pinzas abriéndose
		rp.yRot -= Math.max(0, Mth.sin(t * 0.2F)) * 0.3F; lp.yRot += Math.max(0, Mth.sin(t * 0.2F + 1)) * 0.3F;
		tail.xRot += Mth.sin(t * 0.08F) * 0.05F; tail4.xRot += Mth.sin(t * 0.08F + 1) * 0.08F;
		if (alerta > 0) {   // cola aún más arriba y pinzas abiertas
			tail.xRot += 0.2F * alerta; stinger.xRot += 0.3F * alerta;
			rc.yRot -= 0.3F * alerta; lc.yRot += 0.3F * alerta;
		}
		if (ent > 0) {   // enterrado: solo asoma la punta de la cola
			body.y += 3.2F * ent;
			tail.xRot -= 0.7F * ent;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {   // picotazo con la cola por encima de la cabeza
			float c = campana(a);
			tail.xRot += 0.4F * c; tail2.xRot += 0.4F * c; tail3.xRot += 0.4F * c; stinger.xRot += 0.6F * c;
			rp.yRot += 0.4F * c; lp.yRot -= 0.4F * c;
		}
	}
}
