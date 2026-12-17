package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Oso polar: paso pesado meciendo la cabeza, nado con las patas delanteras, de pie rugiendo y zarpazo. */
public class OsoPolarModel extends AnimalModel {
	private final ModelPart body, head, jaw, rf, lf, rh, lh;

	public OsoPolarModel(final ModelPart root) {
		super(root);
		body = p("body"); head = p("head"); jaw = p("head", "jaw");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, pie = s.valor[1], nado = s.valor[2];
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 20, 40);
		andar(pos, vel, 0.9F, 0.6F, rf, lf, rh, lh);
		head.yRot += Mth.sin(pos * 0.3F) * 0.12F * vel;
		body.zRot += Mth.cos(pos * 0.3F) * 0.03F * vel;
		if (nado > 0) {   // brazadas, patas traseras estiradas
			rf.xRot += (-0.6F + Mth.sin(t * 0.3F) * 0.9F) * nado; lf.xRot += (-0.6F + Mth.sin(t * 0.3F + Mth.PI) * 0.9F) * nado;
			rh.xRot += 1.0F * nado; lh.xRot += 1.0F * nado; head.xRot -= 0.3F * nado;
		}
		if (pie > 0) {
			body.xRot -= 1.0F * pie; body.y -= 2F * pie; head.y -= 11F * pie; head.z += 5F * pie; head.xRot -= 0.4F * pie;
			rf.y -= 11F * pie; lf.y -= 11F * pie; rf.z += 6F * pie; lf.z += 6F * pie; rf.xRot -= 1.2F * pie; lf.xRot -= 1.2F * pie;
			jaw.xRot += (0.5F + Mth.sin(t * 1.5F) * 0.1F) * pie;
		}
		// ataque: se pone de pie rugiendo y cae con un zarpazo de las dos patas
		float g = progreso(s.ataque, t, 18);
		if (g >= 0) {
			float al = g < 0.45F ? Mth.sin(g / 0.45F * Mth.HALF_PI) : Mth.cos((g - 0.45F) / 0.55F * Mth.HALF_PI);
			float zarpa = g > 0.45F ? Mth.sin((g - 0.45F) / 0.55F * Mth.PI) : 0F;
			body.xRot -= 1.0F * al; body.y -= 2F * al; head.y -= 11F * al; head.z += 5F * al; head.xRot -= 0.5F * al;
			rf.y -= 11F * al; lf.y -= 11F * al; rf.z += 6F * al; lf.z += 6F * al;
			rf.xRot -= 1.5F * al + 0.9F * zarpa; lf.xRot -= 1.5F * al + 0.9F * zarpa;
			rf.zRot += 0.35F * al; lf.zRot -= 0.35F * al;
			jaw.xRot += 0.7F * Math.max(al, zarpa);
			head.xRot += 0.5F * zarpa;
		}
	}
}
