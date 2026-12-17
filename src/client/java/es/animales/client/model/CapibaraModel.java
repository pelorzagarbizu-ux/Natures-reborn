package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Capibara: paso tranquilo, orejitas que se agitan, sentada como una estatua y nadando con la cabeza fuera. */
public class CapibaraModel extends AnimalModel {
	private final ModelPart body, head, re, le, rf, lf, rh, lh;

	public CapibaraModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("head"); re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		andar(pos, vel, 0.8F, 0.8F, rf, lf, rh, lh);
		mirar(head, s, 15, 30);
		float sacude = Mth.sin(t * 0.07F) > 0.95F ? Mth.sin(t * 3F) * 0.4F : 0;   // sacudida de orejas
		re.zRot += sacude; le.zRot -= sacude;
		head.y += Mth.sin(t * 0.04F) * 0.2F;
		if (s.sentado) {
			body.xRot -= 0.35F; body.y += 2.5F; head.y += 0.5F;
			rh.xRot -= 1.4F; lh.xRot -= 1.4F; rh.y += 3F; lh.y += 3F; rh.z -= 2F; lh.z -= 2F;
		}
	}
}
