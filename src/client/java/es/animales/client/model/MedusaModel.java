package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Medusa: la campana late (se contrae y se estira) y los tentáculos ondulan con retraso. */
public class MedusaModel extends AnimalModel {
	private final ModelPart body, skirt, t0, t1, a0, a1;

	public MedusaModel(final ModelPart root) {
		super(root);
		body = p("body"); skirt = p("body", "skirt");
		t0 = p("body", "skirt", "tentacles_0"); t1 = p("body", "skirt", "tentacles_1");
		a0 = p("body", "skirt", "arm_0"); a1 = p("body", "skirt", "arm_1");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks;
		float latido = Mth.sin(t * 0.15F);
		body.xScale = body.zScale = 1F - latido * 0.08F;
		body.yScale = 1F + latido * 0.1F;
		body.y += Mth.sin(t * 0.15F - 0.5F) * 1.2F;
		skirt.xScale = skirt.zScale = 1F + latido * 0.12F;
		t0.xRot += Mth.sin(t * 0.15F - 1.2F) * 0.15F; t1.zRot += Mth.sin(t * 0.15F - 1.5F) * 0.15F;
		a0.xRot += Mth.sin(t * 0.1F) * 0.2F; a1.zRot += Mth.sin(t * 0.1F + 1) * 0.2F;
		body.yRot += t * 0.005F;
	}
}
