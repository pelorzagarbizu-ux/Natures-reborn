package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Hiena: andar desgarbado con la grupa caída, crin que se eriza al atacar, cabeza baja y risa con la boca abierta. */
public class HienaModel extends AnimalModel {
	private final ModelPart body, mane, tail, head, jaw, re, le, rf, lf, rh, lh;

	public HienaModel(final ModelPart root) {
		super(root);
		body = p("body"); mane = p("body", "mane"); tail = p("body", "tail"); head = p("head"); jaw = p("head", "jaw");
		re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 20, 45);
		head.xRot += 0.15F;   // siempre algo cabizbaja
		andar(pos, vel, 1.0F, 0.9F, rf, lf, rh, lh);
		body.zRot += Mth.cos(pos * 0.45F) * 0.04F * vel;   // contoneo
		tail.zRot += Mth.sin(t * 0.2F) * 0.2F;
		if (s.agresivo) {   // crin erizada, orejas atrás, cola arriba
			mane.yScale = 1.5F; re.xRot += 0.5F; le.xRot += 0.5F; tail.xRot -= 0.8F;
		}
		float a = progreso(s.especial[0], t, 40);
		if (a >= 0) {   // risa: cabeza arriba a sacudidas y boca abierta
			float e = entrada(a);
			head.xRot -= (0.5F + Mth.sin(t * 2.2F) * 0.12F) * e;
			jaw.xRot += (0.5F + Mth.sin(t * 2.2F) * 0.3F) * e;
		}
		float g = progreso(s.ataque, t, 8);
		if (g >= 0) {
			float c = campana(g);
			head.xRot += 0.4F * c; jaw.xRot += 0.8F * c; rf.xRot -= 0.5F * c;
		}
	}
}
