package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.LoboArtico;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class LoboArticoModel extends AnimalModel {
	private final ModelPart body, tail, head, jaw, rEar, lEar, rf, lf, rh, lh;

	public LoboArticoModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.head = p("head"); this.jaw = p("head", "jaw");
		this.rEar = p("head", "right_ear"); this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.4F);
		andar(pos, vel, 1.1F, 0.75F, rf, lf, rh, lh);
		mirar(this.head, s, 25, 40);
		this.tail.zRot = Mth.sin(t * 0.12F) * 0.15F;
		this.tail.xRot += Mth.cos(pos * 0.75F) * 0.2F * vel;

		// agresivo: cabeza baja, orejas atrás, enseña los dientes, cola rígida
		if (s.agresivo) {
			this.head.xRot += 0.25F;
			this.head.y += 1.0F;
			this.rEar.xRot += 0.7F; this.lEar.xRot += 0.7F;
			this.jaw.xRot += 0.25F + Mth.sin(t * 0.5F) * 0.05F;
			this.tail.xRot -= 0.4F;
		}
		// aullido: hocico al cielo, boca en "o"
		float au = progreso(s.especial[LoboArtico.ESP_AULLAR], t, 60);
		if (au >= 0) {
			float e = entrada(au);
			this.head.xRot -= 1.1F * e;
			this.head.y -= 1.0F * e;
			this.jaw.xRot += 0.45F * e;
			this.body.xRot -= 0.15F * e;
			this.rh.xRot += 0.3F * e; this.lh.xRot += 0.3F * e;
			this.rEar.xRot += 0.4F * e; this.lEar.xRot += 0.4F * e;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float c = campana(a);
			this.head.z -= 2.0F * c;
			this.jaw.xRot += 0.7F * c;
		}
	}
}
