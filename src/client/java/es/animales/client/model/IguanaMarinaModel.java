package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Iguana marina: patas abiertas como un lagarto, toma el sol aplastada y estornuda sal. */
public class IguanaMarinaModel extends Cuadrupedo4Model {

	public IguanaMarinaModel(final ModelPart root) {
		super(root);
		ritmo = 1.0F; pasta = false;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		body.yRot += Mth.cos(s.walkAnimationPos * 1.0F) * 0.15F * s.walkAnimationSpeed;
		tail.yRot += Mth.cos(s.walkAnimationPos * 1.0F) * 0.3F * s.walkAnimationSpeed;
		float sol = progreso(s.especial[1], t, 200);
		if (sol >= 0) { float e = entrada(sol); body.y += 1.5F * e; head.y += 1.5F * e; head.xRot -= 0.3F * e; }
		float est = progreso(s.especial[2], t, 14);
		if (est >= 0) { head.xRot -= 0.5F * campana(est); }
		float n = s.valor[1];
		if (n > 0) {   // nada con la cola, patas pegadas
			rf.xRot = 1.2F * n; lf.xRot = 1.2F * n; rh.xRot = 1.2F * n; lh.xRot = 1.2F * n;
			tail.yRot += Mth.sin(t * 0.4F) * 0.6F * n; body.yRot += Mth.sin(t * 0.4F + 1) * 0.15F * n;
		}
	}
}
