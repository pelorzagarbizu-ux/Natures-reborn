package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Jaguar: paso poderoso con los omóplatos marcados, acecho pegado al suelo, nado y mordisco con la cabeza ladeada. */
public class JaguarModel extends AnimalModel {
	private final ModelPart body, tail, tip, head, jaw, rf, lf, rh, lh;

	public JaguarModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); tip = p("body", "tail", "tail_tip"); head = p("head"); jaw = p("head", "jaw");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, ag = s.valor[0], nado = s.valor[2];
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 25, 45);
		andar(pos, vel, 1.0F, 0.75F, rf, lf, rh, lh);
		body.zRot += Mth.cos(pos * 0.375F) * 0.03F * vel;
		tail.xRot += Mth.sin(t * 0.08F) * 0.1F; tail.yRot += Mth.sin(t * 0.06F) * 0.2F;
		tip.xRot -= Mth.sin(t * 0.1F) * 0.4F;
		if (ag > 0) {
			body.y += 3F * ag; head.y += 3.5F * ag; head.xRot -= 0.15F * ag;
			rf.y += 2F * ag; lf.y += 2F * ag; rh.xRot += 0.5F * ag; lh.xRot += 0.5F * ag; tip.xRot += Mth.sin(t * 0.5F) * 0.4F * ag;
		}
		if (nado > 0) {
			body.y += 3F * nado; head.xRot -= 0.4F * nado;
			rf.xRot += Mth.sin(t * 0.4F) * 0.8F * nado; lf.xRot -= Mth.sin(t * 0.4F) * 0.8F * nado;
			tail.xRot += 0.9F * nado;
		}
		float g = progreso(s.ataque, t, 9);
		if (g >= 0) {
			float c = campana(g);
			head.zRot += 0.4F * c; head.xRot += 0.3F * c; jaw.xRot += 0.9F * c;
			rf.xRot -= 1.2F * c; lf.xRot -= 1.0F * c;
		}
	}
}
