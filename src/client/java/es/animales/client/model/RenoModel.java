package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Reno: trote alto, cabeza que se balancea con las astas, orejas, colita, y escarbar la nieve con la pezuña. */
public class RenoModel extends AnimalModel {
	private final ModelPart body, tail, neck, head, re, le, rf, lf, rh, lh;

	public RenoModel(final ModelPart root) {
		super(root); this.ataqueComun = 3;
		body = p("body"); tail = p("body", "tail"); neck = p("neck"); head = p("neck", "head");
		re = p("neck", "head", "right_ear"); le = p("neck", "head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(neck, s, 1.3F);
		neck.yRot += Mth.clamp(s.yRot, -40, 40) * Mth.DEG_TO_RAD;
		head.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;
		andar(pos, vel, 1.1F, 0.7F, rf, lf, rh, lh);
		neck.xRot += Mth.cos(pos * 1.4F) * 0.06F * vel;
		tail.xRot += Mth.sin(t * 0.3F) * 0.2F;
		re.zRot -= Mth.sin(t * 0.1F) * 0.15F; le.zRot += Mth.sin(t * 0.1F + 1) * 0.15F;
		float a = progreso(s.especial[0], t, 60);
		if (a >= 0) {   // escarba: cabeza abajo, pezuña delantera rascando
			float e = entrada(a);
			neck.xRot += 0.9F * e; head.xRot += 0.4F * e;
			rf.xRot += (-0.6F + Mth.sin(t * 0.9F) * 0.6F) * e;
		}
	}
}
