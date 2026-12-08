package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cangrejo: anda de lado moviendo las ocho patas, mueve los ojos y abre y cierra las pinzas. */
public class CangrejoModel extends AnimalModel {
	private final ModelPart body, ojos, rc, lc, rp, lp;
	private final ModelPart[] patas = new ModelPart[8];

	public CangrejoModel(final ModelPart root) {
		super(root);
		body = p("body"); ojos = p("body", "eyes");
		rc = p("body", "right_claw"); lc = p("body", "left_claw");
		rp = p("body", "right_claw", "right_pincer", "right_pincer_tip"); lp = p("body", "left_claw", "left_pincer", "left_pincer_tip");
		for (int k = 0; k < 4; k++) {
			patas[k] = p("body", "right_leg_" + k);
			patas[k + 4] = p("body", "left_leg_" + k);
		}
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		body.yRot += Mth.HALF_PI;   // va de lado
		for (int k = 0; k < 8; k++) {
			float f = Mth.sin(pos * 1.6F + k * 1.7F) * vel;
			patas[k].zRot += (k < 4 ? -1 : 1) * Math.max(0, f) * 0.5F;
			patas[k].yRot += Mth.cos(pos * 1.6F + k * 1.7F) * 0.3F * vel;
		}
		body.y -= Math.abs(Mth.sin(pos * 1.6F)) * 0.5F * vel;
		ojos.xRot += Mth.sin(t * 0.07F) * 0.15F;
		rp.xRot += Math.max(0, Mth.sin(t * 0.09F)) * 0.4F;
		lp.xRot += Math.max(0, Mth.sin(t * 0.08F + 2)) * 0.4F;
		float c = progreso(s.especial[0], t, 30);
		if (c >= 0) {   // levanta las pinzas amenazando
			float e = entrada(c);
			rc.xRot -= 0.8F * e; lc.xRot -= 0.8F * e; rp.xRot += Math.abs(Mth.sin(t * 1.2F)) * 0.6F * e; lp.xRot += Math.abs(Mth.sin(t * 1.2F + 1)) * 0.6F * e;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) { rc.yRot -= 0.8F * campana(a); rp.xRot += 0.7F * campana(a); }
	}
}
