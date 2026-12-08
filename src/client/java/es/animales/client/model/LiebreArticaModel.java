package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Liebre ártica: corre a saltos larguísimos con las orejas pegadas al lomo. */
public class LiebreArticaModel extends Cuadrupedo4Model {

	public LiebreArticaModel(final ModelPart root) {
		super(root);
		ritmo = 0.9F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float salto = s.valor[1];
		if (salto > 0) {
			rh.xRot += 1.3F * salto; lh.xRot += 1.3F * salto; rf.xRot -= 1.1F * salto; lf.xRot -= 1.1F * salto;
			re.xRot += 0.9F * salto; le.xRot += 0.9F * salto; body.xRot += 0.2F * salto;
		}
		head.xRot += Mth.sin(t * 0.8F) > 0.9F ? 0.05F : 0;
	}
}
