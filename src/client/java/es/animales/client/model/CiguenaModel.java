package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cigüeña: crotora echando la cabeza atrás y castañeteando el pico. */
public class CiguenaModel extends Ave4Model {

	public CiguenaModel(final ModelPart root) {
		super(root);
		ritmo = 0.7F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[2], t, 50);
		if (c >= 0) {
			float e = entrada(c);
			neck.xRot -= 1.6F * e; head.xRot -= 0.9F * e; beak.xRot += Mth.sin(t * 3F) * 0.12F * e;
			rw.zRot += 0.2F * e; lw.zRot -= 0.2F * e;
		}
	}
}
