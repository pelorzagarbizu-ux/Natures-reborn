package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.OsoNegro;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Oso negro: cuerpo corpulento de pelaje oscuro, hocico claro, orejas redondas y garras. */
public class OsoNegroModel extends Cuadrupedo4Model {

	public OsoNegroModel(final ModelPart root) {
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
			case OsoNegro.OLFATEAR -> {
				head.xRot += (0.25F + 0.12F * Mth.sin(t * 3F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
			}
			case OsoNegro.RASCARSE -> {
				lh.xRot += (-0.9F + 0.5F * Mth.sin(t * 6F)) * e;
				body.zRot += (0.08F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.15F) * e;
			}
			case OsoNegro.SACUDIRSE -> {
				body.zRot += (0.18F * Mth.sin(t * 9F)) * e;
				head.zRot += (0.25F * Mth.sin(t * 9F)) * e;
				tail.yRot += (0.5F * Mth.sin(t * 9F)) * e;
			}
			case OsoNegro.ESTIRARSE -> {
				body.xRot += (-0.12F) * e;
				rf.xRot += (-0.8F) * e;
				lf.xRot += (-0.8F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.35F) * e;
			}
			case OsoNegro.OTEAR -> {
				head.xRot += (-0.45F) * e;
				body.xRot += (-0.12F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.35F)) * e;
			}
			case OsoNegro.DESCANSAR -> {
				body.y += (1F) * e;
				head.xRot += (0.3F) * e;
				tail.yRot += (0.3F + 0.15F * Mth.sin(t * 0.8F)) * e;
			}
			default -> {}
		}
	}
}
