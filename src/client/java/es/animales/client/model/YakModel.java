package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Yak: paso pesado; con jinete levanta la cabeza. */
public class YakModel extends Cuadrupedo4Model {

	public YakModel(final ModelPart root) {
		super(root);
		ritmo = 0.6F; amp = 0.8F; topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		if (s.valor[2] > 0) { head.xRot -= 0.25F; }
		tail.zRot += Mth.sin(t * 0.12F) * 0.2F;
	}
}
