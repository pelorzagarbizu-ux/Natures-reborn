package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Gorila: anda sobre los nudillos; se yergue y se golpea el pecho; come sentado. */
public class GorilaModel extends AnimalModel {
	private final ModelPart body, head, ra, la, rl, ll;

	public GorilaModel(final ModelPart root) {
		super(root);
		body = p("body"); head = p("head"); ra = p("right_arm"); la = p("left_arm"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.3F);
		float a1 = Mth.cos(pos * 0.7F) * 0.7F * vel;
		ra.xRot += a1; ll.xRot += a1; la.xRot -= a1; rl.xRot -= a1;
		body.zRot += Mth.sin(pos * 0.7F) * 0.05F * vel;
		head.zRot -= Mth.sin(pos * 0.7F) * 0.04F * vel;
		mirar(head, s, 25, 40);
		head.yRot += Mth.sin(t * 0.05F) * 0.1F;
		float pe = progreso(s.especial[es.animales.entity.Gorila.ESP_PECHO], t, 40);
		if (pe >= 0) {   // de pie golpeándose el pecho con los puños alternos
			float k = entrada(pe);
			body.xRot += 0.9F * k; body.y -= 3F * k; body.z += 1F * k;
			head.y -= 6F * k; head.z += 3.5F * k; head.xRot -= 0.25F * k;
			ra.y -= 6F * k; la.y -= 6F * k; ra.z += 4F * k; la.z += 4F * k;
			float g = Mth.sin(t * 1.6F);
			ra.xRot += (-2.0F + Math.max(0, g) * 0.7F) * k; la.xRot += (-2.0F + Math.max(0, -g) * 0.7F) * k;
			ra.yRot += 0.6F * k; la.yRot -= 0.6F * k;
			ra.zRot -= 0.3F * k; la.zRot += 0.3F * k;
		}
		float co = progreso(s.especial[es.animales.entity.Gorila.ESP_COMER], t, 80);
		if (co >= 0) {   // sentado llevándose comida a la boca
			float k = entrada(co);
			body.xRot += 0.5F * k; body.y += 1.5F * k;
			rl.xRot -= 1.4F * k; ll.xRot -= 1.4F * k; rl.y += 2F * k; ll.y += 2F * k;
			ra.xRot -= (1.6F + Mth.sin(t * 0.3F) * 0.3F) * k; ra.y -= 3F * k; ra.z += 2F * k;
			head.y -= 1F * k; head.xRot += Mth.sin(t * 0.6F) * 0.1F * k;
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {   // golpe con los dos brazos desde arriba
			float c = campana(a);
			ra.xRot -= 2.4F * c; la.xRot -= 2.4F * c; ra.y -= 3F * c; la.y -= 3F * c; body.xRot -= 0.2F * c;
		}
	}
}
