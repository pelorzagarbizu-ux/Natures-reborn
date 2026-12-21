package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.LeonMarino;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** León marino: cuerpo largo y liso, cuello grueso, hocico afilado con bigotes y aletas largas. */
public class LeonMarinoModel extends Cuadrupedo4Model {

	public LeonMarinoModel(final ModelPart root) {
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
			case LeonMarino.LADRAR -> {
				head.xRot += (-0.7F) * e;
				body.xRot += (-0.25F) * e;
				head.yRot += (0.25F * Mth.sin(t * 2F)) * e;
				rf.xRot += (-0.4F) * e;
				lf.xRot += (-0.4F) * e;
			}
			case LeonMarino.ERGUIRSE -> {
				body.xRot += (-0.6F) * e;
				body.y += (-3F) * e;
				head.xRot += (0.2F) * e;
				head.yRot += (0.4F * Mth.sin(t * 0.4F)) * e;
			}
			case LeonMarino.RASCARSE -> {
				lh.xRot += (-0.9F + 0.5F * Mth.sin(t * 6F)) * e;
				body.zRot += (0.05F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
			}
			case LeonMarino.SACUDIRSE -> {
				body.zRot += (0.12F * Mth.sin(t * 9F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 9F)) * e;
				tail.yRot += (0.4F * Mth.sin(t * 9F)) * e;
			}
			case LeonMarino.ESTIRARSE -> {
				body.xRot += (0.12F) * e;
				rf.xRot += (-0.8F) * e;
				lf.xRot += (-0.8F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.35F) * e;
			}
			case LeonMarino.DESCANSAR -> {
				body.y += (3F) * e;
				head.xRot += (0.25F) * e;
				rf.xRot += (-0.4F) * e;
				lf.xRot += (-0.4F) * e;
			}
			default -> {}
		}
	}
}
