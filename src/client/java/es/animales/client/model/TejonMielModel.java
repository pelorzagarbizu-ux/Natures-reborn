package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.TejonMiel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tejón de miel: se pone de pie para asaltar colmenas con las garras. */
public class TejonMielModel extends Cuadrupedo4Model {

	public TejonMielModel(final ModelPart root) {
		super(root);
		ritmo = 1.0F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 60);
		if (c >= 0) {
			float e = entrada(c);
			body.xRot -= 1.0F * e; body.y -= 3F * e; head.y -= 6F * e; head.z += 3F * e;
			rf.y -= 6F * e; lf.y -= 6F * e; rf.z += 4F * e; lf.z += 4F * e;
			rf.xRot -= (1.6F + Mth.sin(t * 1.5F) * 0.5F) * e; lf.xRot -= (1.6F - Mth.sin(t * 1.5F) * 0.5F) * e;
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
			case TejonMiel.OLFATEAR -> {
				head.xRot += (0.6F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.05F) * e;
			}
			case TejonMiel.CAVAR -> {
				head.xRot += (0.5F) * e;
				body.xRot += (0.15F) * e;
				rf.xRot += (-0.6F + -0.9F * Mth.sin(t * 4.5F)) * e;
				lf.xRot += (-0.6F + 0.9F * Mth.sin(t * 4.5F)) * e;
			}
			case TejonMiel.GRUNIR -> {
				head.xRot += (0.1F + 0.1F * Mth.sin(t * 4F)) * e;
				head.y += (0.5F) * e;
				body.xRot += (-0.05F) * e;
				tail.xRot += (0.3F) * e;
			}
			case TejonMiel.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.06F) * e;
			}
			case TejonMiel.ALERTA -> {
				head.xRot += (-0.25F) * e;
				head.yRot += (0.7F * Mth.sin(t * 0.09F)) * e;
				tail.xRot += (0.25F) * e;
			}
			case TejonMiel.TUMBARSE -> {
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
