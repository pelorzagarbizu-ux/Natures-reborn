package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Morsa: avanza a empujones apoyada en las aletas, duerme tumbada de lado y nada ondulando la parte trasera. */
public class MorsaModel extends AnimalModel {
	private final ModelPart body, rear, rhf, lhf, head, rf, lf;

	public MorsaModel(final ModelPart root) {
		super(root);
		body = p("body"); rear = p("body", "rear"); rhf = p("body", "rear", "right_hind_flipper"); lhf = p("body", "rear", "left_hind_flipper");
		head = p("head"); rf = p("right_front_leg"); lf = p("left_front_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float nado = s.valor[2];
		cabezaCria(head, s, 1.3F);
		float emp = Mth.sin(pos * 0.6F) * vel;
		rf.xRot += emp * 0.6F; lf.xRot += emp * 0.6F;
		body.y += Mth.abs(emp) * 1.2F; head.y += Mth.abs(emp) * 1.2F;
		rear.xRot += Mth.sin(pos * 0.6F + 1) * 0.15F * vel;
		mirar(head, s, 20, 35);
		if (nado > 0) {
			rear.xRot += Mth.sin(t * 0.3F) * 0.3F * nado;
			rhf.xRot += Mth.sin(t * 0.3F) * 0.5F * nado; lhf.xRot += Mth.sin(t * 0.3F) * 0.5F * nado;
			rf.xRot += 1.0F * nado; lf.xRot += 1.0F * nado;
		}
		float si = progreso(s.especial[es.animales.entity.Morsa.ESP_SIESTA], t, 600);
		if (si >= 0) {   // de lado, respirando hondo
			float k = Mth.clamp(Math.min(si, 1 - si) * 30F, 0F, 1F);
			body.zRot += 1.2F * k; head.zRot += 1.0F * k; head.y += 3F * k; body.y += 3F * k;
			rf.zRot -= 1.0F * k; lf.zRot += 0.4F * k;
			body.yScale = 1F + Mth.sin(t * 0.08F) * 0.03F * k;
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {   // colmillazo hacia abajo
			float c = campana(a);
			head.xRot += 0.8F * c; head.y -= 1F * c;
		}
	}
}
