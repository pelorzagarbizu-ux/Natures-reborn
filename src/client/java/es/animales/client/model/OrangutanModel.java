package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Orangutan;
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
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Orangutan.OLFATEAR_MANO -> {
				ra.xRot += (-2.1F + 0.08F * Mth.sin(t * 2F)) * e;
				head.xRot += (0.2F + 0.08F * Mth.sin(t * 2F)) * e;
				head.yRot += (0.15F * Mth.sin(t * 0.7F)) * e;
			}
			case Orangutan.PEINARSE -> {
				la.xRot += (-2.5F + 0.2F * Mth.sin(t * 4F)) * e;
				la.zRot += (-0.3F) * e;
				head.zRot += (-0.2F) * e;
				body.zRot += (0.04F * Mth.sin(t * 2F)) * e;
			}
			case Orangutan.RASCAR_BARRIGA -> {
				ra.xRot += (-0.9F + 0.3F * Mth.sin(t * 3.5F)) * e;
				ra.zRot += (0.4F) * e;
				body.zRot += (0.1F) * e;
				head.xRot += (0.2F) * e;
			}
			case Orangutan.MIRAR_ARRIBA -> {
				head.xRot += (-0.55F + 0.05F * Mth.sin(t * 1.5F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.6F)) * e;
			}
			case Orangutan.BOSTEZAR -> {
				head.xRot += (-0.7F + 0.1F * Mth.sin(t * 1F)) * e;
				body.xRot += (-0.1F) * e;
				ra.xRot += (-0.4F) * e;
				la.xRot += (-0.4F) * e;
			}
			case Orangutan.ESTIRAR_BRAZOS -> {
				ra.xRot += (-2.8F + 0.1F * Mth.sin(t * 1.5F)) * e;
				la.xRot += (-2.8F + 0.1F * Mth.sin(t * 1.5F + 0.8F)) * e;
				ra.zRot += (-0.3F) * e;
				la.zRot += (0.3F) * e;
				head.xRot += (-0.3F) * e;
				body.xRot += (-0.1F) * e;
			}
			default -> {}
		}
	}
}
