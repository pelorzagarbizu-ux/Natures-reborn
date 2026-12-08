package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class LeopardoNievesModel extends AnimalModel {
	private final ModelPart body, tail, tailMid, tailTip, head, jaw, rEar, lEar, rf, lf, rh, lh;

	public LeopardoNievesModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.tailMid = p("body", "tail", "tail_mid");
		this.tailTip = p("body", "tail", "tail_mid", "tail_tip"); this.head = p("head"); this.jaw = p("head", "jaw");
		this.rEar = p("head", "right_ear"); this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, acecho = s.valor[0];
		cabezaCria(this.head, s, 1.4F);

		andar(pos, vel, 1.0F * (1 - acecho * 0.4F), 0.8F, rf, lf, rh, lh);
		this.body.zRot += Mth.cos(pos * 0.8F) * 0.04F * vel;
		mirar(this.head, s, 30, 45);
		// la cola larguísima ondula en ola, casi tocando el suelo
		this.tail.zRot = Mth.sin(t * 0.06F) * 0.25F;
		this.tailMid.zRot = Mth.sin(t * 0.06F - 0.8F) * 0.3F;
		this.tailTip.zRot = Mth.sin(t * 0.06F - 1.6F) * 0.35F;
		this.tailTip.xRot += Mth.sin(t * 0.1F) * 0.2F;

		if (acecho > 0) {
			this.body.y += 3.0F * acecho;
			this.head.y += 3.5F * acecho; this.head.z -= 1.0F * acecho;
			this.rEar.xRot += 0.8F * acecho; this.lEar.xRot += 0.8F * acecho;
			this.tail.xRot -= 0.6F * acecho;
			this.tailTip.zRot += Mth.sin(t * 0.7F) * 0.6F * acecho;
			this.rf.y += 1.5F * acecho; this.lf.y += 1.5F * acecho;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.rf.xRot -= 1.6F * c; this.lf.xRot -= 1.2F * c;
			this.jaw.xRot += 0.6F * c;
			this.head.z -= 1.0F * c;
		}
	}
}
