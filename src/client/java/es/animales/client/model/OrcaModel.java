package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Orca: nada potente y asoma la cabeza para espiar (spy-hop). */
public class OrcaModel extends Cetaceo4Model {

	public OrcaModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float e = progreso(s.especial[1], t, 60);
		if (e >= 0) { body.xRot -= 1.3F * entrada(e); }
	}
}
