package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Puma: acecha pegado al suelo y salta con las garras por delante. */
public class PumaModel extends Cuadrupedo4Model {

	public PumaModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float ag = s.valor[0], salto = s.valor[1];
		if (ag > 0) {
			body.y += 3F * ag; head.y += 3F * ag; rf.y += 2F * ag; lf.y += 2F * ag;
			rf.xRot -= 0.5F * ag; lf.xRot -= 0.5F * ag; rh.xRot += 0.5F * ag; lh.xRot += 0.5F * ag;
			tail.yRot += Mth.sin(t * 0.5F) * 0.3F * ag;
		}
		if (salto > 0) {
			rf.xRot -= 1.4F * salto; lf.xRot -= 1.4F * salto; rh.xRot += 1.0F * salto; lh.xRot += 1.0F * salto;
			jaw.xRot += 0.5F * salto; tail.xRot += 0.3F * salto;
		}
	}
}
