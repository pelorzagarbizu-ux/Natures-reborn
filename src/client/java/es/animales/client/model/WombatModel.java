package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Wombat: cava madrigueras echando tierra hacia atrás. */
public class WombatModel extends Cuadrupedo4Model {

	public WombatModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 70);
		if (c >= 0) {
			float e = entrada(c);
			head.xRot += 0.5F * e; body.xRot += 0.2F * e;
			rf.xRot -= (0.5F + Mth.sin(t * 2F) * 0.8F) * e; lf.xRot -= (0.5F - Mth.sin(t * 2F) * 0.8F) * e;
		}
	}
}
