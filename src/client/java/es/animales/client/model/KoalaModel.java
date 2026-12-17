package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class KoalaModel extends AnimalModel {
	private final ModelPart body, head, rEar, lEar, rf, lf, rh, lh;

	public KoalaModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		this.body = p("body");
		this.head = p("head");
		this.rEar = p("head", "right_ear");
		this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float duerme = s.valor[1], abrazado = s.valor[2];
		cabezaCria(this.head, s, 1.3F);

		// pasitos torpes y lentos, balanceándose
		andar(pos, vel, 0.8F, 0.7F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 0.7F) * 0.06F * vel;
		mirar(this.head, s, 20, 35);
		float oreja = Mth.sin(t * 0.03F) > 0.98F ? Mth.sin(t * 2F) * 0.25F : 0;
		this.rEar.zRot -= oreja;
		this.lEar.zRot += oreja;

		// abrazado al tronco: de pie, pegado de frente, con brazos y piernas rodeándolo
		if (abrazado > 0) {
			float e = abrazado;
			for (ModelPart m : new ModelPart[] { body, head, rf, lf, rh, lh }) {
				m.xRot -= 1.45F * e;
			}
			this.body.y -= 3.0F * e; this.body.z -= 1.0F * e;
			this.head.y -= 6.0F * e; this.head.z += 2.5F * e;
			this.rf.y -= 6.5F * e; this.lf.y -= 6.5F * e;
			this.rf.z -= 4.5F * e; this.lf.z -= 4.5F * e;
			this.rf.zRot += 0.5F * e; this.lf.zRot -= 0.5F * e;
			this.rh.y -= 1.0F * e; this.lh.y -= 1.0F * e;
			this.rh.z -= 4.0F * e; this.lh.z -= 4.0F * e;
			this.rh.zRot += 0.4F * e; this.lh.zRot -= 0.4F * e;
		}

		// durmiendo: cabeza caída, respiración lenta y profunda
		if (duerme > 0) {
			this.head.xRot += 0.55F * duerme;
			this.head.y += 1.5F * duerme * (1 - abrazado);
			this.body.yScale = 1.0F + Mth.sin(t * 0.05F) * 0.03F * duerme;
			this.rEar.zRot += 0.25F * duerme;
			this.lEar.zRot -= 0.25F * duerme;
			if (abrazado < 0.5F) {
				// tumbado en el suelo hecho un ovillo
				this.body.y += 2.5F * duerme;
				this.head.y += 2.0F * duerme;
				for (ModelPart m : new ModelPart[] { rf, lf, rh, lh }) {
					m.y += 1.5F * duerme;
				}
				this.rf.xRot -= 1.3F * duerme; this.lf.xRot -= 1.3F * duerme;
				this.rh.xRot += 1.3F * duerme; this.lh.xRot += 1.3F * duerme;
			}
		}
	}
}
