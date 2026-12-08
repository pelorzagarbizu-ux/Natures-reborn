package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cisne: si se enfada arquea las alas hacia arriba y echa el cuello atrás bufando. */
public class CisneModel extends Ave4Model {

	public CisneModel(final ModelPart root) {
		super(root);
		ritmo = 0.8F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float e = s.agresivo ? 1F : s.valor[2];
		if (e > 0) {
			rw.zRot += 0.9F * e; lw.zRot -= 0.9F * e; rw.yRot -= 0.3F * e; lw.yRot += 0.3F * e;
			neck.xRot -= 0.5F * e; head.xRot += 0.9F * e;
		}
		neck.xRot += Mth.sin(t * 0.05F) * 0.05F;
	}
}
