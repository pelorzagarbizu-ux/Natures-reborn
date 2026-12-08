package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tapir: trompa que no para de olfatear y nada con las patas. */
public class TapirModel extends Cuadrupedo4Model {
	private final ModelPart trompa;

	public TapirModel(final ModelPart root) {
		super(root);
		trompa = cab("trunk");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		trompa.xRot += Mth.sin(t * 0.2F) * 0.2F; trompa.yRot += Mth.sin(t * 0.13F) * 0.25F;
		float o = progreso(s.especial[1], t, 40);
		if (o >= 0) {
			head.xRot -= 0.5F * entrada(o); trompa.xRot -= (0.8F + Mth.sin(t * 1.2F) * 0.3F) * entrada(o);
		}
		float n = s.valor[1];
		if (n > 0) {   // nadando
			body.y += 2F * n; head.y += 2F * n;
			rf.xRot = Mth.sin(t * 0.4F) * 0.8F; lf.xRot = -Mth.sin(t * 0.4F) * 0.8F;
			rh.xRot = -Mth.sin(t * 0.4F) * 0.8F; lh.xRot = Mth.sin(t * 0.4F) * 0.8F;
		}
	}
}
