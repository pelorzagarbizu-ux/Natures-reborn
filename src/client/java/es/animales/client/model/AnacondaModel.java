package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Anaconda: se enrosca apretando a su presa. */
public class AnacondaModel extends Serpiente4Model {

	public AnacondaModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = s.valor[1];
		if (c > 0) {
			for (int i = 0; i < seg.length; i++) { seg[i].yRot += 0.75F * c; seg[i].zRot += 0.1F * c; }
			head.xRot -= 0.2F * c;
		}
	}
}
