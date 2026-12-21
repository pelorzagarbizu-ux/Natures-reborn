package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.GrilloCueva;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Grillo de cueva: jorobado, sin alas, con antenas larguísimas y patas traseras enormes. */
public class GrilloCuevaModel extends Cuadrupedo4Model {
	protected final ModelPart ar, al, rm, lm;

	public GrilloCuevaModel(final ModelPart root) {
		super(root);
		ritmo = 1.4F; cria = 1.6F;
		ar = p("head", "right_antenna");
		al = p("head", "left_antenna");
		rm = p("right_leg_mid");
		lm = p("left_leg_mid");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		ar.yRot += Mth.sin(t * 0.07F) * 0.15F; al.yRot -= Mth.sin(t * 0.08F + 1F) * 0.15F;
		ar.xRot += Mth.sin(t * 0.05F) * 0.08F; al.xRot += Mth.sin(t * 0.06F + 2F) * 0.08F;
		rm.xRot += Mth.cos(pos * ritmo + 1.6F) * vel; lm.xRot += Mth.cos(pos * ritmo + 3.2F) * vel;
		if (s.accion != 0) {
			this.accion(s);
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
			case GrilloCueva.MOVER_ANTENAS -> {
				head.xRot += (0.1F + 0.1F * Mth.sin(t * 1.8F)) * e;
			}
			case GrilloCueva.LIMPIAR_ANTENA -> {
				rf.xRot += (-1.3F + 0.3F * Mth.sin(t * 1.8F)) * e;
				head.xRot += (0.3F) * e;
				head.zRot += (0.15F) * e;
			}
			case GrilloCueva.SALTITO -> {
				body.y += (-1F * Mth.sin(t * 2.6F)) * e;
				rh.xRot += (0.5F * Mth.sin(t * 2.6F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 2.6F)) * e;
			}
			case GrilloCueva.ESTIRARSE -> {
				rh.xRot += (0.9F) * e;
				lh.xRot += (0.9F) * e;
				body.xRot += (-0.1F) * e;
				head.xRot += (-0.2F) * e;
			}
			case GrilloCueva.ASEARSE -> {
				head.xRot += (0.4F) * e;
				rf.xRot += (-1F + 0.2F * Mth.sin(t * 2.2F)) * e;
				lf.xRot += (-1F + 0.2F * Mth.sin(t * 2.2F + 1F)) * e;
			}
			case GrilloCueva.DESCANSAR -> {
				body.y += (0.8F) * e;
				head.xRot += (0.2F) * e;
			}
			default -> {}
		}
	}
}
