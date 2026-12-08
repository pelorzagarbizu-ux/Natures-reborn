package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Narval: se gira panza arriba y cruza los colmillos con otros narvales. */
public class NarvalModel extends Cetaceo4Model {

	public NarvalModel(final ModelPart root) {
		super(root);
		frec = 0.22F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 50);
		if (c >= 0) { body.zRot += Mth.PI * entrada(c); }
	}
}
