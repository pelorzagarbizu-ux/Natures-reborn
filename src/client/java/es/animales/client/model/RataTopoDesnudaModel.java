package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.RataTopoDesnuda;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Rata topo desnuda: cuerpo arrugado, incisivos fuera de la boca y cola fina. */
public class RataTopoDesnudaModel extends Cuadrupedo4Model {

	public RataTopoDesnudaModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F; cria = 1.6F;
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
			case RataTopoDesnuda.ROER -> {
				head.xRot += (0.25F + 0.12F * Mth.sin(t * 2.6F)) * e;
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
			}
			case RataTopoDesnuda.CAVAR -> {
				rf.xRot += (0.9F * Mth.sin(t * 1.8F)) * e;
				lf.xRot += (0.9F * Mth.sin(t * 1.8F + 3.1F)) * e;
				body.xRot += (0.15F) * e;
				head.xRot += (0.35F) * e;
			}
			case RataTopoDesnuda.LIMPIAR_CARA -> {
				rf.xRot += (-1.4F + 0.2F * Mth.sin(t * 1.6F)) * e;
				lf.xRot += (-1.4F + 0.2F * Mth.sin(t * 1.6F + 2F)) * e;
				head.xRot += (0.3F) * e;
				body.xRot += (-0.2F) * e;
			}
			case RataTopoDesnuda.ESTIRARSE -> {
				body.xRot += (-0.2F) * e;
				rf.xRot += (-0.7F) * e;
				lf.xRot += (-0.7F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.3F) * e;
			}
			case RataTopoDesnuda.HUSMEAR -> {
				head.yRot += (0.45F * Mth.sin(t * 0.4F)) * e;
				head.xRot += (-0.2F + 0.1F * Mth.sin(t * 2F)) * e;
			}
			case RataTopoDesnuda.AMONTONARSE -> {
				body.y += (1F) * e;
				head.xRot += (0.3F) * e;
				rh.xRot += (-0.3F) * e;
				lh.xRot += (-0.3F) * e;
				tail.zRot += (0.2F * Mth.sin(t * 0.8F)) * e;
			}
			default -> {}
		}
	}
}
