package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.OsoPardo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class OsoPardoModel extends AnimalModel {
	private final ModelPart body, head, jaw, rf, lf, rh, lh;

	public OsoPardoModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.head = p("head"); this.jaw = p("head", "jaw");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);

		// andar pesado de plantígrado: hombros que ruedan y cabeza que se balancea
		andar(pos, vel, 0.9F, 0.6F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 0.6F) * 0.06F * vel;
		this.head.yRot += Mth.sin(pos * 0.6F) * 0.12F * vel;
		mirar(this.head, s, 20, 35);
		this.body.yScale = 1.0F + Mth.sin(t * 0.06F) * 0.012F;
		// olfatea el aire de vez en cuando
		if (Mth.sin(t * 0.04F) > 0.9F) {
			this.head.xRot -= 0.3F;
			this.head.y += Mth.sin(t * 2F) * 0.2F;
		}

		// alzarse sobre las patas traseras rugiendo
		float al = progreso(s.especial[OsoPardo.ESP_ALZARSE], t, 40);
		if (al >= 0) {
			float e = entrada(al);
			this.body.xRot -= 1.1F * e;
			this.body.y -= 2.0F * e; this.body.z += 3.0F * e;
			this.head.y -= 11.0F * e; this.head.z += 5.5F * e;
			this.head.xRot -= 0.4F * e;
			this.jaw.xRot += (0.6F + Mth.sin(t * 2.2F) * 0.1F) * e;
			this.rf.y -= 10.0F * e; this.lf.y -= 10.0F * e;
			this.rf.z += 5.0F * e; this.lf.z += 5.0F * e;
			this.rf.xRot -= 1.2F * e + Mth.sin(t * 0.8F) * 0.2F * e;
			this.lf.xRot -= 1.2F * e - Mth.sin(t * 0.8F) * 0.2F * e;
			this.rf.zRot += 0.3F * e; this.lf.zRot -= 0.3F * e;
		}
		// ataque: se pone de pie rugiendo y cae con un zarpazo de las dos patas
		float a = progreso(s.ataque, t, 18);
		if (a >= 0) {
			float e = a < 0.45F ? Mth.sin(a / 0.45F * Mth.HALF_PI) : Mth.cos((a - 0.45F) / 0.55F * Mth.HALF_PI);
			float zarpa = a > 0.45F ? Mth.sin((a - 0.45F) / 0.55F * Mth.PI) : 0F;
			this.body.xRot -= 1.1F * e;
			this.body.y -= 2.0F * e; this.body.z += 3.0F * e;
			this.head.y -= 11.0F * e; this.head.z += 5.5F * e;
			this.head.xRot -= 0.45F * e - 0.5F * zarpa;
			this.rf.y -= 10.0F * e; this.lf.y -= 10.0F * e;
			this.rf.z += 5.0F * e; this.lf.z += 5.0F * e;
			this.rf.xRot -= 1.5F * e + 0.9F * zarpa; this.lf.xRot -= 1.5F * e + 0.9F * zarpa;
			this.rf.zRot += 0.35F * e; this.lf.zRot -= 0.35F * e;
			this.jaw.xRot += 0.7F * Math.max(e, zarpa);
		}
	}
}
