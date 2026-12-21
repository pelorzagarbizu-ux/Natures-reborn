package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Pulpo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pulpo: brazos que ondulan cada uno a su ritmo, manto que respira y brazos que se lanzan al atacar. */
public class PulpoModel extends AnimalModel {
	private final ModelPart body, head, a0, a1, a2, a3, a4, a5, a6, a7, t0, t1, t2, t3, t4, t5, t6, t7;
	private final ModelPart[] brazos = new ModelPart[8];
	private final ModelPart[] puntas = new ModelPart[8];

	public PulpoModel(final ModelPart root) {
		super(root);
		body = p("body");
		for (int k = 0; k < 8; k++) {
			brazos[k] = p("body", "arm" + k);
			puntas[k] = p("body", "arm" + k, "arm" + k + "_tip");
		}
		head = body;
		a0 = brazos[0]; a1 = brazos[1]; a2 = brazos[2]; a3 = brazos[3]; a4 = brazos[4]; a5 = brazos[5]; a6 = brazos[6]; a7 = brazos[7];
		t0 = puntas[0]; t1 = puntas[1]; t2 = puntas[2]; t3 = puntas[3]; t4 = puntas[4]; t5 = puntas[5]; t6 = puntas[6]; t7 = puntas[7];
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
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Pulpo.ONDEAR -> {
				a0.xRot += (0.5F * Mth.sin(t * 1.5F)) * e;
				t0.xRot += (0.7F * Mth.sin(t * 1.5F + -1F)) * e;
				a1.xRot += (0.5F * Mth.sin(t * 1.5F + 0.8F)) * e;
				t1.xRot += (0.7F * Mth.sin(t * 1.5F + -0.2F)) * e;
				a2.xRot += (0.5F * Mth.sin(t * 1.5F + 1.6F)) * e;
				t2.xRot += (0.7F * Mth.sin(t * 1.5F + 0.6F)) * e;
				a3.xRot += (0.5F * Mth.sin(t * 1.5F + 2.4F)) * e;
				t3.xRot += (0.7F * Mth.sin(t * 1.5F + 1.4F)) * e;
				a4.xRot += (0.5F * Mth.sin(t * 1.5F + 3.2F)) * e;
				t4.xRot += (0.7F * Mth.sin(t * 1.5F + 2.2F)) * e;
				a5.xRot += (0.5F * Mth.sin(t * 1.5F + 4F)) * e;
				t5.xRot += (0.7F * Mth.sin(t * 1.5F + 3F)) * e;
				a6.xRot += (0.5F * Mth.sin(t * 1.5F + 4.8F)) * e;
				t6.xRot += (0.7F * Mth.sin(t * 1.5F + 3.8F)) * e;
				a7.xRot += (0.5F * Mth.sin(t * 1.5F + 5.6F)) * e;
				t7.xRot += (0.7F * Mth.sin(t * 1.5F + 4.6F)) * e;
			}
			case Pulpo.ENROLLAR_PUNTAS -> {
				a0.xRot += (-0.25F) * e;
				t0.xRot += (1.2F + 0.1F * Mth.sin(t * 1F)) * e;
				a1.xRot += (-0.25F) * e;
				t1.xRot += (1.2F + 0.1F * Mth.sin(t * 1F + 0.6F)) * e;
				a2.xRot += (-0.25F) * e;
				t2.xRot += (1.2F + 0.1F * Mth.sin(t * 1F + 1.2F)) * e;
				a3.xRot += (-0.25F) * e;
				t3.xRot += (1.2F + 0.1F * Mth.sin(t * 1F + 1.8F)) * e;
				a4.xRot += (-0.25F) * e;
				t4.xRot += (1.2F + 0.1F * Mth.sin(t * 1F + 2.4F)) * e;
				a5.xRot += (-0.25F) * e;
				t5.xRot += (1.2F + 0.1F * Mth.sin(t * 1F + 3F)) * e;
				a6.xRot += (-0.25F) * e;
				t6.xRot += (1.2F + 0.1F * Mth.sin(t * 1F + 3.6F)) * e;
				a7.xRot += (-0.25F) * e;
				t7.xRot += (1.2F + 0.1F * Mth.sin(t * 1F + 4.2F)) * e;
			}
			case Pulpo.PROPULSAR -> {
				body.xRot += (-0.3F) * e;
				a0.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t0.xRot += (-0.5F) * e;
				a1.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t1.xRot += (-0.5F) * e;
				a2.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t2.xRot += (-0.5F) * e;
				a3.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t3.xRot += (-0.5F) * e;
				a4.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t4.xRot += (-0.5F) * e;
				a5.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t5.xRot += (-0.5F) * e;
				a6.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t6.xRot += (-0.5F) * e;
				a7.xRot += (-0.9F + 0.1F * Mth.sin(t * 3F)) * e;
				t7.xRot += (-0.5F) * e;
			}
			case Pulpo.PALPAR -> {
				a0.xRot += (1F + 0.3F * Mth.sin(t * 1.8F)) * e;
				t0.xRot += (-0.6F + 0.3F * Mth.sin(t * 1.8F + 1F)) * e;
				a1.xRot += (0.4F + 0.2F * Mth.sin(t * 1.8F + 0.5F)) * e;
				body.yRot += (0.2F * Mth.sin(t * 0.9F)) * e;
				body.xRot += (0.25F) * e;
			}
			case Pulpo.MIRAR -> {
				body.yRot += (0.6F * Mth.sin(t * 0.8F)) * e;
				body.xRot += (0.2F) * e;
				body.y += (-1F) * e;
				a0.zRot += (0.08F * Mth.sin(t * 0.8F)) * e;
				a1.zRot += (0.08F * Mth.sin(t * 0.8F + 1F)) * e;
				a2.zRot += (0.08F * Mth.sin(t * 0.8F + 2F)) * e;
				a3.zRot += (0.08F * Mth.sin(t * 0.8F + 3F)) * e;
				a4.zRot += (0.08F * Mth.sin(t * 0.8F + 4F)) * e;
				a5.zRot += (0.08F * Mth.sin(t * 0.8F + 5F)) * e;
				a6.zRot += (0.08F * Mth.sin(t * 0.8F + 6F)) * e;
				a7.zRot += (0.08F * Mth.sin(t * 0.8F + 7F)) * e;
			}
			default -> {}
		}
	}
}
