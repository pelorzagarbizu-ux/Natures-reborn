package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.CiempiesGigante;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ciempiés gigante: cuerpo segmentado, patas amarillas, antenas, mandíbulas y cola con dos pinzas. */
public class CiempiesGiganteModel extends Cuadrupedo4Model {
	protected final ModelPart rca, rcb, rcc, rcd, lca, lcb, lcc, lcd, ar, al;

	public CiempiesGiganteModel(final ModelPart root) {
		super(root);
		ritmo = 1.6F; cria = 1.6F;
		rca = p("right_leg_a");
		rcb = p("right_leg_b");
		rcc = p("right_leg_c");
		rcd = p("right_leg_d");
		lca = p("left_leg_a");
		lcb = p("left_leg_b");
		lcc = p("left_leg_c");
		lcd = p("left_leg_d");
		ar = p("head", "right_antenna");
		al = p("head", "left_antenna");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		ar.yRot += Mth.sin(t * 0.08F) * 0.2F; al.yRot -= Mth.sin(t * 0.09F + 1F) * 0.2F;
		ModelPart[] medios = {rca, rcb, rcc, rcd, lca, lcb, lcc, lcd};
		for (int k = 0; k < 8; k++) {
			medios[k].xRot += Mth.cos(pos * ritmo + k * 0.9F) * vel;
		}
		body.yRot += Mth.sin(pos * ritmo) * 0.1F * vel;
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
			case CiempiesGigante.MOVER_ANTENAS -> {
				head.xRot += (0.1F + 0.1F * Mth.sin(t * 1.8F)) * e;
				head.yRot += (0.2F * Mth.sin(t * 1F)) * e;
			}
			case CiempiesGigante.ONDULAR -> {
				body.yRot += (0.25F * Mth.sin(t * 1.6F)) * e;
				tail.yRot += (0.5F * Mth.sin(t * 1.6F)) * e;
			}
			case CiempiesGigante.ENROSCARSE -> {
				body.yRot += (0.5F) * e;
				tail.yRot += (0.9F) * e;
				head.yRot += (0.3F) * e;
			}
			case CiempiesGigante.LIMPIAR_PATAS -> {
				rf.xRot += (-0.9F + 0.3F * Mth.sin(t * 2F)) * e;
				lf.xRot += (-0.9F + 0.3F * Mth.sin(t * 2F + 1.5F)) * e;
				head.xRot += (0.2F) * e;
			}
			case CiempiesGigante.OTEAR -> {
				head.xRot += (-0.35F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.4F)) * e;
			}
			case CiempiesGigante.DESCANSAR -> {
				body.y += (0.8F) * e;
				head.xRot += (0.2F) * e;
			}
			default -> {}
		}
	}
}
