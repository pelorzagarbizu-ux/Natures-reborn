package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cabra montés: trepa por paredes casi verticales y da topetazos. */
public class CabraMontesModel extends Cuadrupedo4Model {

	public CabraMontesModel(final ModelPart root) {
		super(root);
		topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float tr = s.valor[1];
		if (tr > 0) {
			body.xRot -= 0.7F * tr; head.xRot += 0.4F * tr;
			rf.xRot -= 1.0F * tr + Mth.sin(t * 0.6F) * 0.4F; lf.xRot -= 1.0F * tr - Mth.sin(t * 0.6F) * 0.4F;
		}
	}
}
