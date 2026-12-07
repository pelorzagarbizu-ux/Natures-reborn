package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Elefante: paso lento de columnas, orejas abanicando, trompa que se mueve sola, ducha y barrito. */
public class ElefanteModel extends AnimalModel {
	private final ModelPart body, tail, head, trunk, trunk2, trunk3, re, le, rf, lf, rh, lh;

	public ElefanteModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head");
		trunk = p("head", "trunk"); trunk2 = p("head", "trunk", "trunk2"); trunk3 = p("head", "trunk", "trunk2", "trunk3");
		re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.3F);
		andar(pos, vel, 0.55F, 0.5F, rf, lf, rh, lh);
		body.zRot += Mth.sin(pos * 0.5F) * 0.03F * vel;
		head.y += Mth.sin(pos * 1.0F) * 0.5F * vel;
		mirar(head, s, 15, 25);
		// orejas abanicando y trompa curiosa
		re.yRot += Mth.sin(t * 0.12F) * 0.25F; le.yRot -= Mth.sin(t * 0.12F + 0.5F) * 0.25F;
		trunk.xRot += Mth.sin(t * 0.07F) * 0.12F; trunk2.xRot += Mth.sin(t * 0.07F + 0.6F) * 0.15F;
		trunk3.xRot += Mth.sin(t * 0.07F + 1.2F) * 0.2F; trunk.zRot += Mth.sin(t * 0.05F) * 0.08F;
		tail.zRot += Mth.sin(t * 0.1F) * 0.2F;
		float d = progreso(s.especial[es.animales.entity.Elefante.ESP_DUCHA], t, 60);
		if (d >= 0) {   // trompa abajo al agua y luego por encima de la cabeza
			float k = entrada(d);
			float fase = d < 0.4F ? 0 : Mth.clamp((d - 0.4F) * 5, 0, 1);
			trunk.xRot += (0.4F - 2.6F * fase) * k; trunk2.xRot += (0.3F - 1.0F * fase) * k; trunk3.xRot -= 0.6F * fase * k;
			head.xRot += (0.4F - 0.5F * fase) * k;
		}
		float b = progreso(s.especial[es.animales.entity.Elefante.ESP_BARRITO], t, 30);
		if (b >= 0) {
			float k = entrada(b);
			trunk.xRot -= 2.2F * k; trunk2.xRot -= 0.8F * k; trunk3.xRot -= 0.5F * k; head.xRot -= 0.35F * k;
			re.yRot -= 0.9F * k; le.yRot += 0.9F * k;   // orejas desplegadas
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {
			float c = campana(a);
			head.xRot += 0.5F * c; head.z -= 1.5F * c; rf.xRot -= 0.8F * c;
		}
	}
}
