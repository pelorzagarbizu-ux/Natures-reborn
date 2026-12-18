package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Cobra;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cobra real: se alza sobre su cuerpo y abre la capucha. */
public class CobraModel extends Serpiente4Model {
	private final ModelPart capucha, jaw, s0, s1, s2, mid, rear;

	public CobraModel(final ModelPart root) {
		super(root);
		capucha = p("body", "head", "hood");
		jaw = p("body", "head", "jaw");
		s0 = seg[0]; s1 = seg[1]; s2 = seg[2]; mid = seg[4]; rear = seg[7];
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float a = s.valor[1];
		capucha.visible = a > 0.05F;
		capucha.xScale = 0.3F + 0.7F * a;
		if (a > 0) {
			head.xRot -= 0.0F; head.y -= 6.3F * a; seg[0].y -= 6.3F * a;
			seg[0].xRot -= 1.2F * a; seg[1].xRot += 0.9F * a; seg[2].xRot += 0.3F * a;
			head.yRot += Mth.sin(t * 0.15F) * 0.25F * a;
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
			case Cobra.ALZARSE -> {
				capucha.visible = true; capucha.xScale = 0.9F + Mth.sin(t * 0.1F) * 0.08F;
				s0.xRot += (-1.2F) * e;
				s1.xRot += (0.9F) * e;
				s2.xRot += (0.3F) * e;
				head.y += (-6.3F) * e;
				s0.y += (-6.3F) * e;
				head.yRot += (0.2F * Mth.sin(t * 0.7F)) * e;
			}
			case Cobra.BAILE -> {
				capucha.visible = true; capucha.xScale = 0.9F + Mth.sin(t * 0.1F) * 0.08F;
				s0.xRot += (-1.2F) * e;
				s1.xRot += (0.9F) * e;
				s2.xRot += (0.3F) * e;
				head.y += (-6.3F) * e;
				s0.y += (-6.3F) * e;
				head.yRot += (0.6F * Mth.sin(t * 1.4F)) * e;
				s0.yRot += (0.25F * Mth.sin(t * 1.4F + 1F)) * e;
			}
			case Cobra.OTEAR -> {
				head.y += (-1.5F) * e;
				head.yRot += (0.8F * Mth.sin(t * 1.2F)) * e;
				mid.yRot += (0.2F * Mth.sin(t * 1.2F + 1F)) * e;
			}
			case Cobra.BOSTEZAR -> {
				jaw.xRot += (0.55F + 0.06F * Mth.sin(t * 1.2F)) * e;
				head.xRot += (-0.15F) * e;
				head.y += (-1F) * e;
			}
			case Cobra.ONDULAR -> {
				mid.yRot += (0.45F * Mth.sin(t * 1F)) * e;
				rear.yRot += (0.6F * Mth.sin(t * 1F + -1F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 1F + 1F)) * e;
			}
			default -> {}
		}
	}
}
