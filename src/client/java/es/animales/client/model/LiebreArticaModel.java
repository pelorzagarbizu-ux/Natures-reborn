package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.LiebreArtica;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Liebre ártica: corre a saltos larguísimos con las orejas pegadas al lomo. */
public class LiebreArticaModel extends Cuadrupedo4Model {

	public LiebreArticaModel(final ModelPart root) {
		super(root);
		ritmo = 0.9F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float salto = s.valor[1];
		if (salto > 0) {
			rh.xRot += 1.3F * salto; lh.xRot += 1.3F * salto; rf.xRot -= 1.1F * salto; lf.xRot -= 1.1F * salto;
			re.xRot += 0.9F * salto; le.xRot += 0.9F * salto; body.xRot += 0.2F * salto;
		}
		head.xRot += Mth.sin(t * 0.8F) > 0.9F ? 0.05F : 0;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case LiebreArtica.OLFATEAR -> {
				head.xRot += (0.5F + 0.1F * Mth.sin(t * 1.8F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.12F)) * e;
				re.xRot += (0.1F * Mth.sin(t * 0.3F)) * e;
			}
			case LiebreArtica.ESCUCHAR -> {
				re.zRot += (0.18F * Mth.sin(t * 0.2F)) * e;
				le.zRot += (-0.18F * Mth.sin(t * 0.2F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.08F)) * e;
				head.xRot += (-0.15F) * e;
			}
			case LiebreArtica.LIMPIARSE_CARA -> {
				body.xRot += (-0.35F) * e;
				rf.xRot += (-1.5F + 0.3F * Mth.sin(t * 6F)) * e;
				lf.xRot += (-1.5F + -0.3F * Mth.sin(t * 6F)) * e;
				head.xRot += (0.3F) * e;
				re.xRot += (0.5F) * e;
				le.xRot += (0.5F) * e;
			}
			case LiebreArtica.ROER -> {
				head.xRot += (0.45F + 0.12F * Mth.sin(t * 6F)) * e;
				body.xRot += (0.08F) * e;
				re.xRot += (0.3F) * e;
				le.xRot += (0.3F) * e;
			}
			case LiebreArtica.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.05F) * e;
			}
			case LiebreArtica.ESTIRARSE -> {
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
				body.xRot += (-0.2F) * e;
				head.xRot += (-0.3F) * e;
				re.xRot += (-0.2F) * e;
				le.xRot += (-0.2F) * e;
			}
			default -> {}
		}
	}
}
