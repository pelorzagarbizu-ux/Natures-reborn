package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class KomodoModel extends AnimalModel {
	private final ModelPart body, tail, tailTip, neck, head, jaw, tongue, rf, lf, rh, lh;

	public KomodoModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.tailTip = p("body", "tail", "tail_tip");
		this.neck = p("neck"); this.head = p("neck", "head"); this.jaw = p("neck", "head", "jaw"); this.tongue = p("neck", "head", "tongue");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.neck, s, 1.3F);

		// paso de reptil: el cuerpo se dobla en S y las patas giran hacia los lados
		float ola = Mth.sin(pos * 0.7F) * vel;
		this.body.yRot += ola * 0.2F;
		this.neck.yRot -= ola * 0.25F;
		this.tail.yRot -= ola * 0.35F + Mth.sin(t * 0.05F) * 0.08F;
		this.tailTip.yRot -= ola * 0.4F + Mth.sin(t * 0.05F - 1F) * 0.12F;
		this.rf.yRot += ola * 0.9F; this.lh.yRot += ola * 0.9F;
		this.lf.yRot += ola * 0.9F; this.rh.yRot += ola * 0.9F;
		this.rf.xRot += Mth.abs(ola) * -0.4F; this.lf.xRot += Mth.abs(ola) * -0.4F;
		this.neck.yRot += Mth.clamp(s.yRot, -35, 35) * Mth.DEG_TO_RAD;
		this.head.xRot += Mth.clamp(s.xRot, -20, 20) * Mth.DEG_TO_RAD;

		// lengua bífida que sale a "probar" el aire, más a menudo si está agresivo
		float frec = s.agresivo ? 0.5F : 0.25F;
		this.tongue.visible = Mth.sin(t * frec) > 0.5F;
		this.tongue.zScale = 0.7F + Mth.abs(Mth.sin(t * 2.0F)) * 0.6F;
		this.jaw.xRot += this.tongue.visible ? 0.08F : 0;

		// mordisco: cabeza adelante con la boca muy abierta
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.neck.z -= 2.0F * c;
			this.jaw.xRot += 0.8F * c;
			this.head.xRot -= 0.25F * c;
		}
	}
}
