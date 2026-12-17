package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ornitorrinco: anda torpe y pegado al suelo, bucea remando y hurga con el pico de un lado a otro. */
public class OrnitorrincoModel extends AnimalModel {
	private final ModelPart body, tail, head, bill, rf, lf, rh, lh;

	public OrnitorrincoModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); tail = p("body", "tail"); head = p("head"); bill = p("head", "bill");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float nado = s.valor[1];
		cabezaCria(head, s, 1.35F);
		andar(pos, vel * (1 - nado), 0.9F, 1.2F, rf, lf, rh, lh);
		body.zRot += Mth.sin(pos * 1.2F) * 0.1F * vel;
		mirar(head, s, 15, 30);
		head.yRot += Mth.sin(t * 0.3F) * 0.25F;   // hurgando
		bill.xRot += Mth.sin(t * 0.3F) * 0.05F;
		if (nado > 0) {
			rf.xRot += Mth.sin(t * 0.7F) * 1.0F * nado; lf.xRot -= Mth.sin(t * 0.7F) * 1.0F * nado;
			rh.xRot += 1.2F * nado; lh.xRot += 1.2F * nado;
			tail.xRot += Mth.sin(t * 0.35F) * 0.3F * nado;
		}
	}
}
