package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Rinoceronte: paso pesado, orejas giratorias, cabeza baja si está enfadado, escarba antes de cargar. */
public class RinoceronteModel extends AnimalModel {
	private final ModelPart body, tail, head, re, le, rf, lf, rh, lh;

	public RinoceronteModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head");
		re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.35F);
		andar(pos, vel, 0.8F, 0.7F, rf, lf, rh, lh);
		body.y += Mth.abs(Mth.sin(pos * 0.7F)) * 0.6F * vel;
		mirar(head, s, 12, 25);
		re.yRot += Mth.sin(t * 0.15F) * 0.3F; le.yRot -= Mth.sin(t * 0.13F) * 0.3F;
		tail.zRot += Mth.sin(t * 0.2F) * 0.3F;
		float baja = s.valor[1];
		head.xRot += 0.35F * baja; head.y += 1.0F * baja; re.xRot -= 0.5F * baja; le.xRot -= 0.5F * baja;
		float e = progreso(s.especial[es.animales.entity.Rinoceronte.ESP_ESCARBAR], t, 20);
		if (e >= 0) {
			rf.xRot += Mth.sin(t * 1.4F) * 0.7F; head.xRot += 0.3F; tail.xRot -= 0.8F;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			head.xRot -= 0.7F * c; head.z -= 2F * c;
		}
	}
}
