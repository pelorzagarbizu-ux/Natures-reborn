package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.MantaRaya;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Manta raya: aleteo lento en tres tramos (cada tramo va con más retraso), cuernos cefálicos, cola en dos tramos, y salto fuera del agua. */
public class MantaRayaModel extends AnimalModel {
	private final ModelPart body, head, rw, lw, rTip, lTip, rTip2, lTip2, hornR, hornL, tail, tailTip;

	public MantaRayaModel(final ModelPart root) {
		super(root);
		body = p("body"); head = p("body", "head");
		rw = p("body", "right_wing"); lw = p("body", "left_wing");
		rTip = p("body", "right_wing", "right_wing_tip"); lTip = p("body", "left_wing", "left_wing_tip");
		rTip2 = p("body", "right_wing", "right_wing_tip", "right_wing_tip2"); lTip2 = p("body", "left_wing", "left_wing_tip", "left_wing_tip2");
		hornR = p("body", "head", "right_horn"); hornL = p("body", "head", "left_horn");
		tail = p("body", "tail"); tailTip = p("body", "tail", "tail_tip");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, salto = s.valor[1];
		float a = Mth.sin(t * 0.12F), b = Mth.sin(t * 0.12F - 0.7F), c = Mth.sin(t * 0.12F - 1.4F);
		rw.zRot += a * 0.35F; lw.zRot -= a * 0.35F;
		rTip.zRot += b * 0.4F; lTip.zRot -= b * 0.4F;
		rTip2.zRot += c * 0.45F; lTip2.zRot -= c * 0.45F;
		body.y -= a * 1.2F;
		hornR.xRot += Mth.sin(t * 0.2F) * 0.15F; hornL.xRot += Mth.sin(t * 0.2F + 1) * 0.15F;
		tail.yRot += Mth.sin(t * 0.1F) * 0.2F;
		tailTip.yRot += Mth.sin(t * 0.1F - 0.8F) * 0.3F;
		if (salto > 0) {   // en el aire: aletas abiertas del todo y algo de giro
			body.xRot -= 0.4F * salto; body.zRot += 0.25F * salto;
			rw.zRot = -0.2F * salto; lw.zRot = 0.2F * salto;
			rTip.zRot *= 1 - salto; lTip.zRot *= 1 - salto; rTip2.zRot *= 1 - salto; lTip2.zRot *= 1 - salto;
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
			case MantaRaya.PLANEAR -> {
				rw.zRot += (-0.25F) * e;
				lw.zRot += (0.25F) * e;
				rTip.zRot += (-0.15F) * e;
				lTip.zRot += (0.15F) * e;
				rTip2.zRot += (-0.1F) * e;
				lTip2.zRot += (0.1F) * e;
				body.zRot += (0.06F * Mth.sin(t * 0.4F)) * e;
			}
			case MantaRaya.ALETEO_RAPIDO -> {
				rw.zRot += (0.6F * Mth.sin(t * 0.3F)) * e;
				lw.zRot += (-0.6F * Mth.sin(t * 0.3F)) * e;
				rTip.zRot += (0.69F * Mth.sin(t * 0.3F + -0.7F)) * e;
				lTip.zRot += (-0.69F * Mth.sin(t * 0.3F + -0.7F)) * e;
				rTip2.zRot += (0.78F * Mth.sin(t * 0.3F + -1.4F)) * e;
				lTip2.zRot += (-0.78F * Mth.sin(t * 0.3F + -1.4F)) * e;
				body.y += (1.5F * Mth.sin(t * 0.3F)) * e;
			}
			case MantaRaya.VOLTERETA -> {
				body.xRot += (0.9F * Mth.sin(t * 0.25F)) * e;
				rw.zRot += (0.3F * Mth.sin(t * 0.25F)) * e;
				lw.zRot += (-0.3F * Mth.sin(t * 0.25F)) * e;
				rTip.zRot += (0.345F * Mth.sin(t * 0.25F + -0.7F)) * e;
				lTip.zRot += (-0.345F * Mth.sin(t * 0.25F + -0.7F)) * e;
				rTip2.zRot += (0.39F * Mth.sin(t * 0.25F + -1.4F)) * e;
				lTip2.zRot += (-0.39F * Mth.sin(t * 0.25F + -1.4F)) * e;
			}
			case MantaRaya.ALIMENTARSE -> {
				head.xRot += (0.25F) * e;
				hornR.yRot += (0.6F) * e;
				hornL.yRot += (-0.6F) * e;
				body.xRot += (-0.12F) * e;
				rw.zRot += (0.2F * Mth.sin(t * 0.1F)) * e;
				lw.zRot += (-0.2F * Mth.sin(t * 0.1F)) * e;
				rTip.zRot += (0.23F * Mth.sin(t * 0.1F + -0.7F)) * e;
				lTip.zRot += (-0.23F * Mth.sin(t * 0.1F + -0.7F)) * e;
				rTip2.zRot += (0.26F * Mth.sin(t * 0.1F + -1.4F)) * e;
				lTip2.zRot += (-0.26F * Mth.sin(t * 0.1F + -1.4F)) * e;
			}
			case MantaRaya.ONDULAR_COLA -> {
				tail.yRot += (0.6F * Mth.sin(t * 0.5F)) * e;
				tailTip.yRot += (0.8F * Mth.sin(t * 0.5F + -0.9F)) * e;
				body.zRot += (0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case MantaRaya.CURIOSEAR -> {
				head.yRot += (0.4F * Mth.sin(t * 0.8F)) * e;
				body.zRot += (0.2F) * e;
				body.yRot += (0.15F * Mth.sin(t * 0.8F)) * e;
			}
			default -> {}
		}
	}
}
