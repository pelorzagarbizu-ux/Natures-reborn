package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Kiwi: duerme de día con la cabeza escondida y de noche sondea el suelo con el pico buscando gusanos. */
public class KiwiModel extends Ave4Model {

	public KiwiModel(final ModelPart root) {
		super(root);
		ritmo = 1.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float d = s.valor[2];
		if (d > 0) { head.xRot += 1.2F * d; head.y += 2F * d; body.y += 1.5F * d; rl.y += 1.5F * d; ll.y += 1.5F * d; }
	}
}
