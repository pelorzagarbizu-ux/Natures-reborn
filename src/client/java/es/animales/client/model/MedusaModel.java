package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Medusa;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Medusa: la campana late (se contrae y se estira) y los tentáculos ondulan con retraso. */
public class MedusaModel extends AnimalModel {
	private final ModelPart body, skirt, t0, t1, t2, t3, a0, a1, a2, a3;

	public MedusaModel(final ModelPart root) {
		super(root);
		body = p("body"); skirt = p("body", "skirt");
		t0 = p("body", "skirt", "tentacles_0"); t1 = p("body", "skirt", "tentacles_1");
		t2 = p("body", "skirt", "tentacles_2"); t3 = p("body", "skirt", "tentacles_3");
		a0 = p("body", "skirt", "arm_0"); a1 = p("body", "skirt", "arm_1");
		a2 = p("body", "skirt", "arm_2"); a3 = p("body", "skirt", "arm_3");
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
		t2.zRot += Mth.sin(t * 0.15F - 1.0F) * 0.12F; t3.xRot += Mth.sin(t * 0.15F - 1.8F) * 0.12F;
		a2.xRot += Mth.sin(t * 0.1F + 2) * 0.2F; a3.zRot += Mth.sin(t * 0.1F + 3) * 0.2F;
		a0.xRot += Mth.sin(t * 0.1F) * 0.2F; a1.zRot += Mth.sin(t * 0.1F + 1) * 0.2F;
		body.yRot += t * 0.005F;
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Medusa.PULSAR_FUERTE -> {
				body.yScale += (0.2F * Mth.sin(t * 0.5F)) * e;
				t0.xRot += (0.2F * Mth.sin(t * 0.5F + 1F)) * e;
				t1.zRot += (0.2F * Mth.sin(t * 0.5F + 1F)) * e;
			}
			case Medusa.ONDULAR_TENTACULOS -> {
				t0.xRot += (0.3F * Mth.sin(t * 0.35F)) * e;
				t1.zRot += (0.3F * Mth.sin(t * 0.35F + 1F)) * e;
				t2.zRot += (0.3F * Mth.sin(t * 0.35F + 2F)) * e;
				t3.xRot += (0.3F * Mth.sin(t * 0.35F + 3F)) * e;
			}
			case Medusa.ABRIR_BRAZOS -> {
				a0.xRot += (0.45F + 0.1F * Mth.sin(t * 0.3F)) * e;
				a1.zRot += (0.45F + 0.1F * Mth.sin(t * 0.3F + 1F)) * e;
				a2.xRot += (-0.45F + 0.1F * Mth.sin(t * 0.3F + 2F)) * e;
				a3.zRot += (-0.45F + 0.1F * Mth.sin(t * 0.3F + 3F)) * e;
			}
			case Medusa.GIRAR -> {
				body.yRot += (0.9F * Mth.sin(t * 0.35F)) * e;
				t0.xRot += (0.2F) * e;
				t1.zRot += (0.2F) * e;
			}
			case Medusa.ENCOGERSE -> {
				body.yScale += (-0.18F) * e;
				a0.xRot += (0.3F) * e;
				a1.zRot += (0.3F) * e;
				t2.xRot += (0.25F) * e;
				t3.zRot += (0.25F) * e;
			}
			case Medusa.INCLINARSE -> {
				body.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
				body.xRot += (0.15F * Mth.sin(t * 0.3F + 1F)) * e;
				t0.zRot += (0.2F * Mth.sin(t * 0.3F + 0.5F)) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
