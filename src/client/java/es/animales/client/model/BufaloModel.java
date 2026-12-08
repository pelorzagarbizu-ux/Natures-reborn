package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Búfalo: carga con la cabeza gacha y los cuernos por delante. */
public class BufaloModel extends Cuadrupedo4Model {

	public BufaloModel(final ModelPart root) {
		super(root);
		topetazo = true; ritmo = 0.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = s.valor[1];
		if (c > 0) { head.xRot += 0.5F * c; head.y += 1F * c; body.xRot += 0.06F * c; tail.xRot -= 0.8F * c; }
	}
}
