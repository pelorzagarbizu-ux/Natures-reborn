package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Marmota;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Marmota: se pone de pie vigilando y silba para avisar a las demás. */
public class MarmotaModel extends Cuadrupedo4Model {

	public MarmotaModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float d = s.valor[1];
		if (d > 0) {
			body.xRot -= 1.3F * d; body.y -= 2F * d; head.y -= 5F * d; head.z += 3F * d; head.xRot -= 0.3F * d;
			rf.y -= 5F * d; lf.y -= 5F * d; rf.z += 3F * d; lf.z += 3F * d; rf.xRot -= 0.6F * d; lf.xRot -= 0.6F * d;
			tail.xRot += 1.0F * d;
		}
		float w = progreso(s.especial[1], t, 20);
		if (w >= 0) { head.xRot -= 0.5F * campana(w); }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Marmota.OLFATEAR -> {
				head.xRot += (0.55F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.11F)) * e;
				body.xRot += (0.04F) * e;
			}
			case Marmota.ROER -> {
				head.xRot += (0.4F + 0.12F * Mth.sin(t * 6F)) * e;
				body.xRot += (-0.25F) * e;
				body.y += (-1F) * e;
				rf.xRot += (-1.1F) * e;
				lf.xRot += (-1.1F) * e;
			}
			case Marmota.LIMPIARSE_CARA -> {
				body.xRot += (-0.3F) * e;
				body.y += (-1F) * e;
				rf.xRot += (-1.5F + 0.3F * Mth.sin(t * 6F)) * e;
				lf.xRot += (-1.5F + -0.3F * Mth.sin(t * 6F)) * e;
				head.xRot += (0.3F) * e;
			}
			case Marmota.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.06F) * e;
			}
			case Marmota.SACUDIR_COLA -> {
				tail.zRot += (0.5F * Mth.sin(t * 5F)) * e;
				tail.xRot += (0.2F) * e;
			}
			case Marmota.TUMBARSE -> {
				body.y += (3F) * e;
				head.y += (2.5F) * e;
				rf.y += (3.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (3.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (3.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (3.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			default -> {}
		}
	}
}
