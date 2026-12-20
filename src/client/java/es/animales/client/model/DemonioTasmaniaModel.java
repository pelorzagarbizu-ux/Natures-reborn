package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.DemonioTasmania;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Demonio de Tasmania: abre la boca de par en par y chilla sacudiendo la cabeza. */
public class DemonioTasmaniaModel extends Cuadrupedo4Model {

	public DemonioTasmaniaModel(final ModelPart root) {
		super(root);
		ritmo = 1.1F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 30);
		if (c >= 0) {
			float e = entrada(c);
			jaw.xRot += 0.9F * e; head.xRot -= 0.4F * e; head.zRot += Mth.sin(t * 1.5F) * 0.2F * e;
			re.xRot -= 0.4F * e; le.xRot -= 0.4F * e;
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
			case DemonioTasmania.OLFATEAR -> {
				head.xRot += (0.6F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.05F) * e;
			}
			case DemonioTasmania.GRUNIR -> {
				jaw.xRot += (0.55F + 0.12F * Mth.sin(t * 4F)) * e;
				head.xRot += (-0.2F) * e;
				head.zRot += (0.12F * Mth.sin(t * 3F)) * e;
				re.xRot += (-0.3F) * e;
				le.xRot += (-0.3F) * e;
			}
			case DemonioTasmania.ESCUCHAR -> {
				re.zRot += (0.2F * Mth.sin(t * 0.2F)) * e;
				le.zRot += (-0.2F * Mth.sin(t * 0.2F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.08F)) * e;
			}
			case DemonioTasmania.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.05F) * e;
			}
			case DemonioTasmania.ESTIRARSE -> {
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
				body.xRot += (-0.15F) * e;
				head.xRot += (-0.35F) * e;
				tail.xRot += (0.2F) * e;
			}
			case DemonioTasmania.TUMBARSE -> {
				body.y += (2F) * e;
				head.y += (1.5F) * e;
				rf.y += (2.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (2.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (2.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (2.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			default -> {}
		}
	}
}
