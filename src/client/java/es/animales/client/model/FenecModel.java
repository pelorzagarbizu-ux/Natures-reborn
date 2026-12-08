package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Fénec: orejas gigantes que giran como radares y excava en la arena con las patas delanteras. */
public class FenecModel extends Cuadrupedo4Model {

	public FenecModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F; cria = 1.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		re.yRot += Mth.sin(t * 0.07F) * 0.5F; le.yRot -= Mth.sin(t * 0.08F + 2) * 0.5F;
		float c = progreso(s.especial[1], t, 60);
		if (c >= 0) {
			float e = entrada(c);
			head.xRot += 0.6F * e; body.xRot += 0.3F * e;
			rf.xRot -= (0.6F + Mth.sin(t * 2.2F) * 0.7F) * e; lf.xRot -= (0.6F - Mth.sin(t * 2.2F) * 0.7F) * e;
			tail.xRot -= 0.5F * e;
		}
	}
}
