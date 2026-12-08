package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Tigre;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class TigreModel extends AnimalModel {
	private final ModelPart body, tail, tailTip, head, jaw, rEar, lEar, rf, lf, rh, lh;

	public TigreModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.tail = p("body", "tail");
		this.tailTip = p("body", "tail", "tail_tip");
		this.head = p("head");
		this.jaw = p("head", "jaw");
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
		float t = s.ageInTicks;
		float pos = s.walkAnimationPos;
		float vel = s.walkAnimationSpeed;
		float acecho = s.valor[0];

		// paso felino: largo y suave, con los hombros rodando
		andar(pos, vel, 0.95F * (1 - acecho * 0.4F), 0.7F, rf, lf, rh, lh);
		this.body.zRot += Mth.cos(pos * 0.7F) * 0.04F * vel;
		this.head.zRot -= Mth.cos(pos * 0.7F) * 0.03F * vel;
		cabezaCria(this.head, s, 1.4F);
		mirar(this.head, s, 30, 45);

		// respiración y orejas atentas
		this.body.yScale = 1.0F + Mth.sin(t * 0.07F) * 0.015F;
		float oreja = Mth.sin(t * 0.05F) > 0.97F ? Mth.sin(t * 1.8F) * 0.3F : 0;
		this.rEar.zRot -= oreja;
		this.lEar.zRot += oreja * 0.6F;

		// cola: cuelga y se balancea; la punta tiene vida propia
		this.tail.zRot = Mth.sin(t * 0.06F) * 0.2F;
		this.tail.xRot += Mth.cos(pos * 0.7F) * 0.15F * vel;
		this.tailTip.xRot += Mth.sin(t * 0.12F) * 0.25F;
		this.tailTip.zRot = Mth.sin(t * 0.09F + 1F) * 0.3F;

		// acecho: pecho al suelo, cabeza baja y adelantada, orejas pegadas, punta de la cola nerviosa
		if (acecho > 0) {
			this.body.y += 2.6F * acecho;
			this.body.xRot += 0.05F * acecho;
			this.head.y += 3.2F * acecho;
			this.head.z -= 1.0F * acecho;
			this.head.xRot += 0.15F * acecho;
			this.rEar.xRot += 0.7F * acecho;
			this.lEar.xRot += 0.7F * acecho;
			this.tail.xRot -= 0.5F * acecho;
			this.tailTip.zRot += Mth.sin(t * 0.6F) * 0.5F * acecho;
			for (ModelPart pata : new ModelPart[] { rf, lf }) {
				pata.y += 1.5F * acecho;
				pata.z -= 1.0F * acecho;
			}
		}

		// rugido: levanta la cabeza y abre las fauces
		float r = progreso(s.especial[Tigre.ESP_RUGIDO], t, 30);
		if (r >= 0) {
			float c = entrada(r);
			this.head.xRot -= 0.55F * c;
			this.jaw.xRot += (0.75F + Mth.sin(t * 2.5F) * 0.08F) * c;
			this.rEar.xRot += 0.6F * c;
			this.lEar.xRot += 0.6F * c;
			this.body.xRot -= 0.06F * c;
		}

		// zarpazo con una pata delantera y mordisco
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.rf.xRot -= 1.7F * c;
			this.rf.zRot += 0.3F * c;
			this.rf.y -= 2.0F * c;
			this.head.z -= 1.2F * c;
			this.jaw.xRot += 0.6F * c;
		}
	}
}
