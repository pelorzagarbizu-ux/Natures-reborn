package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Gacela: brinca con las cuatro patas tiesas (stotting) y no para de mover la colita. */
public class GacelaModel extends Cuadrupedo4Model {

	public GacelaModel(final ModelPart root) {
		super(root);
		ritmo = 1.0F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		tail.yRot += Mth.sin(t * 1.3F) * 0.5F;
		float b = s.valor[1];
		if (b > 0) {   // en el aire: patas rígidas hacia abajo, lomo arqueado
			rf.xRot *= 1 - b; lf.xRot *= 1 - b; rh.xRot *= 1 - b; lh.xRot *= 1 - b;
			body.xRot -= 0.1F * b; head.xRot -= 0.3F * b; tail.xRot -= 1F * b;
		}
	}
}
