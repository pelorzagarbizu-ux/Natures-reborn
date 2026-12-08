package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Martín pescador: se lanza en picado al agua con las alas pegadas. */
public class MartinPescadorModel extends Ave4Model {

	public MartinPescadorModel(final ModelPart root) {
		super(root);
		aleteo = 1.8F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float p = s.valor[2];
		if (p > 0) {
			body.xRot += 1.2F * p; rw.zRot = 0.1F; lw.zRot = -0.1F; rw.yRot -= 0.4F * p; lw.yRot += 0.4F * p;
			head.xRot += 0.6F * p;
		}
	}
}
