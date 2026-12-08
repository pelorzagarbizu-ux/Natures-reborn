package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Guepardo: paso elástico, galope desbocado en el esprint (espalda que se encoge y se estira), jadeo tumbado. */
public class GuepardoModel extends AnimalModel {
	private final ModelPart body, tail, tip, head, jaw, rf, lf, rh, lh;

	public GuepardoModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); tip = p("body", "tail", "tail_tip"); head = p("head"); jaw = p("head", "jaw");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float agot = s.valor[1], sprint = s.valor[2], ag = s.valor[0];
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 25, 45);
		if (sprint > 0.3F) {   // galope: delanteras juntas, traseras juntas
			float g = Mth.cos(pos * 0.9F) * 1.3F * vel;
			rf.xRot += g; lf.xRot += g * 0.85F; rh.xRot -= g; lh.xRot -= g * 0.85F;
			body.xRot += Mth.sin(pos * 0.9F) * 0.15F * vel; body.yScale = 1.0F;
			tail.xRot += 0.9F; tip.xRot += Mth.sin(t * 0.8F) * 0.3F;
		} else {
			andar(pos, vel, 1.0F, 0.85F, rf, lf, rh, lh);
			tail.yRot += Mth.sin(t * 0.1F) * 0.3F;
			tip.xRot -= Mth.sin(t * 0.1F) * 0.4F;
		}
		if (ag > 0) {
			body.y += 2.5F * ag; head.y += 3F * ag; rf.y += 1.5F * ag; lf.y += 1.5F * ag;
			rh.xRot += 0.4F * ag; lh.xRot += 0.4F * ag; tail.xRot += 0.5F * ag;
		}
		if (agot > 0) {   // tumbado jadeando
			body.y += 4.5F * agot; head.y += 4F * agot; body.yRot += 0.08F * agot;
			rf.xRot -= 1.5F * agot; lf.xRot -= 1.5F * agot; rf.y += 4F * agot; lf.y += 4F * agot;
			rh.xRot += 1.5F * agot; lh.xRot += 1.5F * agot; rh.y += 4F * agot; lh.y += 4F * agot;
			jaw.xRot += (0.4F + Mth.sin(t * 1.4F) * 0.15F) * agot;
			body.yScale = 1.0F + Mth.sin(t * 1.4F) * 0.04F * agot;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float c = campana(a);
			rf.xRot -= 1.4F * c; lf.xRot -= 1.4F * c; jaw.xRot += 0.6F * c;
		}
	}
}
