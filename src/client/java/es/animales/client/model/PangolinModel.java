package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pangolín: se enrolla en una bola acorazada escondiendo la cabeza bajo la cola. */
public class PangolinModel extends Cuadrupedo4Model {

	public PangolinModel(final ModelPart root) {
		super(root);
		ritmo = 1.1F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float b = s.valor[1];
		rf.visible = lf.visible = rh.visible = lh.visible = b < 0.5F;
		if (b > 0) {
			body.xRot += 1.2F * b; body.y += 3F * b;
			head.xRot += 2.0F * b; head.y += 4F * b; head.z += 3F * b;
			tail.xRot -= 2.4F * b;
		}
	}
}
