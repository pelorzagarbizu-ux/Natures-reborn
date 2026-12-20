package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.RanaCueva;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Rana de cueva: cuerpo pálido, ojos enormes, patas traseras largas y dedos palmeados. */
public class RanaCuevaModel extends Cuadrupedo4Model {

	public RanaCuevaModel(final ModelPart root) {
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
			case RanaCueva.CROAR -> {
				head.xRot += (-0.3F + 0.18F * Mth.sin(t * 2.2F)) * e;
				body.xRot += (0.08F + 0.05F * Mth.sin(t * 2.2F)) * e;
			}
			case RanaCueva.OTEAR -> {
				head.xRot += (-0.4F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.4F)) * e;
			}
			case RanaCueva.LIMPIARSE_OJO -> {
				rf.xRot += (-1.3F + 0.25F * Mth.sin(t * 2F)) * e;
				head.zRot += (0.2F) * e;
			}
			case RanaCueva.ESTIRAR_PATAS -> {
				rh.xRot += (1F) * e;
				lh.xRot += (1F) * e;
				body.xRot += (-0.1F) * e;
			}
			case RanaCueva.HINCHARSE -> {
				body.y += (0.5F * Mth.sin(t * 1.4F)) * e;
				head.xRot += (0.1F + 0.08F * Mth.sin(t * 1.4F)) * e;
			}
			case RanaCueva.DESCANSAR -> {
				body.y += (1F) * e;
				head.xRot += (0.3F) * e;
			}
			default -> {}
		}
	}
}
