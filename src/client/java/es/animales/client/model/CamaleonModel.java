package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Camaleón: paso vacilante adelante y atrás, ojos que giran cada uno a su aire y lengua disparada. */
public class CamaleonModel extends AnimalModel {
	private final ModelPart body, tail, tail2, head, re, le, tongue, rf, lf, rh, lh;

	public CamaleonModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); tail = p("body", "tail"); tail2 = p("body", "tail", "tail2"); head = p("head");
		re = p("head", "right_eye"); le = p("head", "left_eye"); tongue = p("head", "tongue");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.3F);
		andar(pos, vel, 0.7F, 0.9F, rf, lf, rh, lh);
		body.yRot += Mth.sin(t * 0.3F) * 0.05F * vel;   // balanceo dudoso
		mirar(head, s, 15, 25);
		re.yRot += Mth.sin(t * 0.13F) * 0.7F; re.xRot += Mth.sin(t * 0.07F) * 0.4F;
		le.yRot += Mth.sin(t * 0.11F + 2) * 0.7F; le.xRot += Mth.sin(t * 0.09F + 1) * 0.4F;
		tail.xRot += Mth.sin(t * 0.05F) * 0.08F; tail2.xRot += Mth.sin(t * 0.05F + 1) * 0.1F;
		tongue.visible = false;
		float l = progreso(s.especial[es.animales.entity.Camaleon.ESP_LENGUA], t, 12);
		if (l >= 0) {
			tongue.visible = true;
			tongue.zScale = 1F + 7F * campana(l);
			re.yRot = 0; le.yRot = 0;   // los dos ojos miran al frente para apuntar
		}
	}
}
