package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ballena jorobada: ondula despacio, mueve sus aletas larguísimas y salta fuera del agua. */
public class BallenaModel extends Cetaceo4Model {

	public BallenaModel(final ModelPart root) {
		super(root);
		frec = 0.08F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		rf.zRot += Mth.sin(t * 0.05F) * 0.3F; lf.zRot -= Mth.sin(t * 0.05F) * 0.3F;
		float c = progreso(s.especial[1], t, 100);
		if (c >= 0) { head.xRot += Mth.sin(t * 0.1F) * 0.05F * entrada(c); tail.xRot -= 0.3F * entrada(c); }
	}
}
