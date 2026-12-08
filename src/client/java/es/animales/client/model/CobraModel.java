package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cobra real: se alza sobre su cuerpo y abre la capucha. */
public class CobraModel extends Serpiente4Model {
	private final ModelPart capucha;

	public CobraModel(final ModelPart root) {
		super(root);
		capucha = p("body", "head", "hood");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float a = s.valor[1];
		capucha.visible = a > 0.05F;
		capucha.xScale = 0.3F + 0.7F * a;
		if (a > 0) {
			head.xRot -= 0.0F; head.y -= 9F * a; head.z += 1F * a;
			seg[0].xRot -= 1.2F * a; seg[1].xRot += 0.9F * a;
			head.yRot += Mth.sin(t * 0.15F) * 0.25F * a;
		}
	}
}
