package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pulpo: brazos que ondulan cada uno a su ritmo, manto que respira y brazos que se lanzan al atacar. */
public class PulpoModel extends AnimalModel {
	private final ModelPart body;
	private final ModelPart[] brazos = new ModelPart[8];
	private final ModelPart[] puntas = new ModelPart[8];

	public PulpoModel(final ModelPart root) {
		super(root);
		body = p("body");
		for (int k = 0; k < 8; k++) {
			brazos[k] = p("body", "arm" + k);
			puntas[k] = p("body", "arm" + k, "arm" + k + "_tip");
		}
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, v = s.walkAnimationSpeed;
		body.xScale = body.zScale = 1F + Mth.sin(t * 0.15F) * 0.04F;
		for (int k = 0; k < 8; k++) {
			float f = t * (0.12F + v * 0.3F) + k * 0.8F;
			brazos[k].xRot += Mth.sin(f) * 0.25F + v * 0.5F;
			puntas[k].xRot += Mth.sin(f - 1) * 0.35F;
		}
		body.xRot += Mth.sin(t * 0.05F) * 0.1F + v * 0.6F;   // se inclina al nadar
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			for (int k = 0; k < 8; k++) {
				brazos[k].xRot -= 0.9F * c;
			}
		}
	}
}
