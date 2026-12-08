package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Orangután: se cubre de la lluvia con una hoja enorme y trepa alternando los brazos. */
public class OrangutanModel extends Primate4Model {
	private final ModelPart paraguas;

	public OrangutanModel(final ModelPart root) {
		super(root);
		paraguas = p("right_arm", "umbrella");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float lluvia = s.valor[1], trepa = s.valor[2];
		paraguas.visible = lluvia > 0.5F;
		if (lluvia > 0) {
			ra.xRot = -2.9F * lluvia; ra.zRot = 0.2F; head.xRot -= 0.1F;
		}
		if (trepa > 0) {
			body.xRot -= 0.6F * trepa;
			ra.xRot -= (2.6F + Mth.sin(t * 0.5F) * 0.5F) * trepa;
			la.xRot -= (2.6F - Mth.sin(t * 0.5F) * 0.5F) * trepa;
			rl.xRot -= Mth.sin(t * 0.5F) * 0.6F * trepa; ll.xRot += Mth.sin(t * 0.5F) * 0.6F * trepa;
		}
	}
}
