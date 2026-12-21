package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Serval;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Serval: patas larguísimas, orejas enormes, pelaje dorado con manchas negras y cola corta. */
public class ServalModel extends Cuadrupedo4Model {

	public ServalModel(final ModelPart root) {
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
			case Serval.SALTO_CAZA -> {
				body.y += (-3F) * e;
				body.xRot += (-0.35F) * e;
				rf.xRot += (-0.7F) * e;
				lf.xRot += (-0.7F) * e;
				rh.xRot += (0.6F) * e;
				lh.xRot += (0.6F) * e;
				head.xRot += (0.3F) * e;
				tail.xRot += (-0.4F) * e;
			}
			case Serval.OTEAR -> {
				head.xRot += (-0.35F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.4F)) * e;
				re.xRot += (0.2F * Mth.sin(t * 1.2F)) * e;
			}
			case Serval.RASCARSE -> {
				lh.xRot += (-0.9F + 0.5F * Mth.sin(t * 6F)) * e;
				body.zRot += (0.05F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
			}
			case Serval.SACUDIRSE -> {
				body.zRot += (0.12F * Mth.sin(t * 9F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 9F)) * e;
				tail.yRot += (0.4F * Mth.sin(t * 9F)) * e;
			}
			case Serval.ESTIRARSE -> {
				body.xRot += (0.12F) * e;
				rf.xRot += (-0.8F) * e;
				lf.xRot += (-0.8F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.35F) * e;
			}
			case Serval.LAMERSE -> {
				rf.xRot += (-1.2F + 0.1F * Mth.sin(t * 2F)) * e;
				head.xRot += (0.6F + 0.12F * Mth.sin(t * 2F)) * e;
				head.yRot += (-0.4F) * e;
			}
			case Serval.DESCANSAR -> {
				body.y += (4F) * e;
				head.xRot += (0.3F) * e;
				rf.xRot += (-0.4F) * e;
				lf.xRot += (-0.4F) * e;
				tail.yRot += (0.3F + 0.1F * Mth.sin(t * 0.8F)) * e;
			}
			default -> {}
		}
	}
}
