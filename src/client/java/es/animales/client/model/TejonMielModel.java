package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tejón de miel: se pone de pie para asaltar colmenas con las garras. */
public class TejonMielModel extends Cuadrupedo4Model {

	public TejonMielModel(final ModelPart root) {
		super(root);
		ritmo = 1.0F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 60);
		if (c >= 0) {
			float e = entrada(c);
			body.xRot -= 1.0F * e; body.y -= 3F * e; head.y -= 6F * e; head.z += 3F * e;
			rf.y -= 6F * e; lf.y -= 6F * e; rf.z += 4F * e; lf.z += 4F * e;
			rf.xRot -= (1.6F + Mth.sin(t * 1.5F) * 0.5F) * e; lf.xRot -= (1.6F - Mth.sin(t * 1.5F) * 0.5F) * e;
		}
	}
}
