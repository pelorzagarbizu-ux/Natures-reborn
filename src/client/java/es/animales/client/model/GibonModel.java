package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Gibon;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Gibón: brazos larguísimos, sin cola, aro blanco alrededor de la cara y manos claras. */
public class GibonModel extends Primate4Model {

	public GibonModel(final ModelPart root) {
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
			case Gibon.CANTAR -> {
				head.xRot += (-0.8F) * e;
				body.xRot += (-0.15F) * e;
				ra.xRot += (-1F + 0.15F * Mth.sin(t * 2F)) * e;
				la.xRot += (-1F + 0.15F * Mth.sin(t * 2F + 1.5F)) * e;
			}
			case Gibon.DESPIOJARSE -> {
				la.xRot += (-1.8F + 0.12F * Mth.sin(t * 3F)) * e;
				ra.xRot += (-1.2F + 0.2F * Mth.sin(t * 3F + 1.5F)) * e;
				head.xRot += (0.3F) * e;
				head.zRot += (0.25F) * e;
			}
			case Gibon.MOVER_OREJAS -> {
				re.zRot += (0.3F * Mth.sin(t * 4F)) * e;
				le.zRot += (-0.3F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.15F * Mth.sin(t * 0.7F)) * e;
			}
			case Gibon.MASTICAR -> {
				head.xRot += (0.15F + 0.08F * Mth.sin(t * 7F)) * e;
				head.yRot += (0.1F * Mth.sin(t * 3F)) * e;
				la.xRot += (-1.4F) * e;
			}
			case Gibon.RASCARSE -> {
				ll.xRot += (-0.8F + 0.4F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.05F) * e;
			}
			case Gibon.ESTIRARSE -> {
				ra.xRot += (-3F) * e;
				la.xRot += (-3F) * e;
				body.xRot += (-0.15F) * e;
				head.xRot += (-0.3F) * e;
			}
			case Gibon.COLGARSE -> {
				ra.xRot += (-3.1F) * e;
				la.xRot += (-3.1F) * e;
				body.y += (-6F) * e;
				rl.xRot += (0.4F) * e;
				ll.xRot += (0.4F) * e;
				head.xRot += (0.1F) * e;
			}
			default -> {}
		}
	}
}
