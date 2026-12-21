package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Mandril;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Mandril: hocico largo con franja roja y crestas azules, barba anaranjada, cola corta y nalgas de colores. */
public class MandrilModel extends Primate4Model {

	public MandrilModel(final ModelPart root) {
		super(root);
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Mandril.DESPIOJARSE -> {
				la.xRot += (-1.4F + 0.12F * Mth.sin(t * 3F)) * e;
				ra.xRot += (-0.9F + 0.2F * Mth.sin(t * 3F + 1.5F)) * e;
				head.xRot += (0.4F) * e;
				head.zRot += (0.25F) * e;
				body.zRot += (0.08F) * e;
			}
			case Mandril.MOVER_OREJAS -> {
				re.zRot += (0.3F * Mth.sin(t * 4F)) * e;
				le.zRot += (-0.3F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.15F * Mth.sin(t * 0.7F)) * e;
			}
			case Mandril.MASTICAR -> {
				head.xRot += (0.15F + 0.08F * Mth.sin(t * 7F)) * e;
				head.yRot += (0.1F * Mth.sin(t * 3F)) * e;
				la.xRot += (-1.1F) * e;
			}
			case Mandril.ENSENAR_COLMILLOS -> {
				head.xRot += (-0.35F) * e;
				head.yRot += (0.3F * Mth.sin(t * 2F)) * e;
				body.xRot += (-0.2F) * e;
				ra.xRot += (-0.6F) * e;
				la.xRot += (-0.6F) * e;
			}
			case Mandril.RASCARSE -> {
				ll.xRot += (-0.8F + 0.4F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.05F) * e;
			}
			case Mandril.ESTIRARSE -> {
				ra.xRot += (-2.6F) * e;
				la.xRot += (-2.6F) * e;
				body.xRot += (-0.15F) * e;
				head.xRot += (-0.3F) * e;
			}
			default -> {}
		}
	}
}
