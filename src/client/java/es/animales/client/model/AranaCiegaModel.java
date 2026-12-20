package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.AranaCiega;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Araña ciega: pálida, sin ojos, de patas finas y largas, abdomen redondo y quelíceros. */
public class AranaCiegaModel extends Cuadrupedo4Model {
	protected final ModelPart rm0, lm0, rm1, lm1;

	public AranaCiegaModel(final ModelPart root) {
		super(root);
		ritmo = 1.5F; cria = 1.6F;
		rm0 = p("right_leg_mid_a");
		lm0 = p("left_leg_mid_a");
		rm1 = p("right_leg_mid_b");
		lm1 = p("left_leg_mid_b");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		rm0.xRot += Mth.cos(pos * ritmo + 1.6F) * vel; lm0.xRot += Mth.cos(pos * ritmo + 3.2F) * vel;
		rm1.xRot += Mth.cos(pos * ritmo + 4.7F) * vel; lm1.xRot += Mth.cos(pos * ritmo + 0.4F) * vel;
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
			case AranaCiega.PALPAR -> {
				head.xRot += (0.2F + 0.12F * Mth.sin(t * 2.4F)) * e;
				rf.xRot += (-0.5F + 0.25F * Mth.sin(t * 2.4F)) * e;
				lf.xRot += (-0.5F + 0.25F * Mth.sin(t * 2.4F + 1.5F)) * e;
			}
			case AranaCiega.LIMPIAR_PATAS -> {
				rf.xRot += (-0.9F + 0.3F * Mth.sin(t * 1.8F)) * e;
				lf.xRot += (-0.9F + 0.3F * Mth.sin(t * 1.8F + 1.5F)) * e;
				head.xRot += (0.2F) * e;
			}
			case AranaCiega.BALANCEARSE -> {
				body.zRot += (0.1F * Mth.sin(t * 1.6F)) * e;
				head.zRot += (0.08F * Mth.sin(t * 1.6F)) * e;
			}
			case AranaCiega.ASEARSE -> {
				head.xRot += (0.3F) * e;
				rf.xRot += (-1F + 0.2F * Mth.sin(t * 2F)) * e;
				lf.xRot += (-1F + 0.2F * Mth.sin(t * 2F + 0.8F)) * e;
			}
			case AranaCiega.ENCOGERSE -> {
				body.y += (1.2F) * e;
				rf.xRot += (0.5F) * e;
				lf.xRot += (0.5F) * e;
				rh.xRot += (-0.4F) * e;
				lh.xRot += (-0.4F) * e;
			}
			case AranaCiega.DESCANSAR -> {
				body.y += (0.8F) * e;
				head.xRot += (0.2F) * e;
			}
			default -> {}
		}
	}
}
