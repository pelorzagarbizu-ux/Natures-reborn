package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Perezoso: se mueve a cámara lenta, gira la cabeza despacio y cuelga boca abajo de las ramas. */
public class PerezosoModel extends AnimalModel {
	private final ModelPart body, head, rf, lf, rh, lh;

	public PerezosoModel(final ModelPart root) {
		super(root); this.ataqueComun = 1;
		body = p("body"); head = p("head"); rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float colgado = s.valor[1];
		cabezaCria(head, s, 1.35F);
		// patas abiertas a los lados, avance lentísimo
		rf.zRot += 0.5F; lf.zRot -= 0.5F; rh.zRot += 0.5F; lh.zRot -= 0.5F;
		andar(pos, Math.min(1, vel * 3), 0.8F, 1.0F, rf, lf, rh, lh);
		mirar(head, s, 20, 70);
		head.yRot += Mth.sin(t * 0.02F) * 0.4F;
		if (colgado > 0.5F) {   // boca abajo con las garras enganchadas a las hojas
			this.raiz.zRot = Mth.PI;
			this.raiz.y = 39.0F;
			rf.zRot = 0; lf.zRot = 0; rh.zRot = 0; lh.zRot = 0;
			rf.xRot = Mth.sin(t * 0.03F) * 0.1F; lf.xRot = -Mth.sin(t * 0.03F) * 0.1F;
			body.zRot += Mth.sin(t * 0.04F) * 0.06F;
			head.xRot -= 0.6F;
		}
	}
}
