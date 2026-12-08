package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cóndor: planea en círculos con las alas extendidas casi sin aletear. */
public class CondorModel extends Ave4Model {

	public CondorModel(final ModelPart root) {
		super(root);
		aleteo = 0.2F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float v = s.valor[1];
		if (v > 0) {
			rw.zRot -= Mth.sin(t * aleteo) * 0.8F * v - 0.2F * v; lw.zRot += Mth.sin(t * aleteo) * 0.8F * v - 0.2F * v;
			body.zRot += Mth.sin(t * 0.03F) * 0.25F * v;   // inclinación al girar
			tail.xRot -= 0.2F * v;
		}
	}
}
