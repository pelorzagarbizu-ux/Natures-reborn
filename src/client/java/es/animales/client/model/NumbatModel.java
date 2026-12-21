package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Numbat;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Numbat: lomo pardo rojizo con franjas blancas, hocico fino, orejas pequeñas y cola tupida. */
public class NumbatModel extends Cuadrupedo4Model {

	public NumbatModel(final ModelPart root) {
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
			case Numbat.BUSCAR_TERMITAS -> {
				head.xRot += (0.6F + 0.1F * Mth.sin(t * 4F)) * e;
				rf.xRot += (0.6F * Mth.sin(t * 4F)) * e;
				tail.yRot += (0.3F * Mth.sin(t * 1F)) * e;
			}
			case Numbat.OLFATEAR -> {
				head.xRot += (0.35F + 0.12F * Mth.sin(t * 3F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
			}
			case Numbat.RASCARSE -> {
				lh.xRot += (-0.9F + 0.5F * Mth.sin(t * 6F)) * e;
				body.zRot += (0.05F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
			}
			case Numbat.SACUDIRSE -> {
				body.zRot += (0.12F * Mth.sin(t * 9F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 9F)) * e;
				tail.yRot += (0.4F * Mth.sin(t * 9F)) * e;
			}
			case Numbat.ESTIRARSE -> {
				body.xRot += (0.12F) * e;
				rf.xRot += (-0.8F) * e;
				lf.xRot += (-0.8F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.35F) * e;
			}
			case Numbat.OTEAR -> {
				head.xRot += (-0.4F) * e;
				body.xRot += (-0.08F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.35F)) * e;
			}
			case Numbat.SENTARSE -> {
				body.xRot += (-0.7F) * e;
				body.y += (-1F) * e;
				rh.xRot += (-0.8F) * e;
				lh.xRot += (-0.8F) * e;
				head.xRot += (0.4F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
