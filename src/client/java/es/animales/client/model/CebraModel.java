package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cebra: trote, crin que se balancea, pastar con el cuello bajado y coz con las patas traseras. */
public class CebraModel extends AnimalModel {
	private final ModelPart body, tail, neck, head, re, le, rf, lf, rh, lh;

	public CebraModel(final ModelPart root) {
		super(root); this.ataqueComun = 2;
		body = p("body"); tail = p("body", "tail"); neck = p("neck"); head = p("neck", "head");
		re = p("neck", "head", "right_ear"); le = p("neck", "head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		andar(pos, vel, 1.1F, 0.8F, rf, lf, rh, lh);
		neck.xRot += Mth.sin(pos * 0.8F) * 0.08F * vel + Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;
		neck.yRot += Mth.clamp(s.yRot, -35, 35) * Mth.DEG_TO_RAD * 0.6F;
		head.yRot += Mth.clamp(s.yRot, -35, 35) * Mth.DEG_TO_RAD * 0.4F;
		tail.zRot += Mth.sin(t * 0.15F) * 0.25F;
		re.zRot += Mth.sin(t * 0.07F) * 0.15F; le.zRot -= Mth.sin(t * 0.09F) * 0.15F;
		float pa = progreso(s.especial[es.animales.entity.Cebra.ESP_PASTAR], t, 60);
		if (pa >= 0) {
			float k = entrada(pa);
			neck.xRot += 1.5F * k; head.xRot += 0.4F * k + Mth.sin(t * 0.8F) * 0.05F * k;
		}
		float c = progreso(s.especial[es.animales.entity.Cebra.ESP_COZ], t, 14);
		if (c >= 0) {
			float k = campana(c);
			rh.xRot -= 1.4F * k; lh.xRot -= 1.4F * k; body.xRot += 0.25F * k; neck.xRot += 0.4F * k;
		}
	}
}
