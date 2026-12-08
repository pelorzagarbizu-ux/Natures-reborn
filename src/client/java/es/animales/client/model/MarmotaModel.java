package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Marmota: se pone de pie vigilando y silba para avisar a las demás. */
public class MarmotaModel extends Cuadrupedo4Model {

	public MarmotaModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float d = s.valor[1];
		if (d > 0) {
			body.xRot -= 1.3F * d; body.y -= 2F * d; head.y -= 5F * d; head.z += 3F * d; head.xRot -= 0.3F * d;
			rf.y -= 5F * d; lf.y -= 5F * d; rf.z += 3F * d; lf.z += 3F * d; rf.xRot -= 0.6F * d; lf.xRot -= 0.6F * d;
			tail.xRot += 1.0F * d;
		}
		float w = progreso(s.especial[1], t, 20);
		if (w >= 0) { head.xRot -= 0.5F * campana(w); }
	}
}
