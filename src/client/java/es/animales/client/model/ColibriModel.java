package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Colibrí: alas tan rápidas que se ven borrosas; se queda quieto en el aire delante de las flores. */
public class ColibriModel extends Ave4Model {

	public ColibriModel(final ModelPart root) {
		super(root);
		aleteo = 3.1F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float v = s.valor[1];
		body.xRot -= 0.4F * v; head.xRot += 0.2F * v;
		body.y += Mth.sin(t * 0.3F) * 0.5F * v;
		tail.xRot += Mth.sin(t * 0.4F) * 0.1F * v;
	}
}
