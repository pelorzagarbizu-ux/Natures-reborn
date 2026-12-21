package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Coati;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Coatí: hocico largo, antifaz oscuro, manchas blancas junto a los ojos y cola larga anillada. */
public class CoatiModel extends Cuadrupedo4Model {

	public CoatiModel(final ModelPart root) {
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
			case Coati.HURGAR -> {
				head.xRot += (0.55F + 0.1F * Mth.sin(t * 3.5F)) * e;
				head.yRot += (0.35F * Mth.sin(t * 1F)) * e;
				rf.xRot += (0.4F * Mth.sin(t * 3.5F)) * e;
			}
			case Coati.RASCARSE -> {
				lh.xRot += (-0.9F + 0.5F * Mth.sin(t * 6F)) * e;
				body.zRot += (0.05F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
			}
			case Coati.SACUDIRSE -> {
				body.zRot += (0.12F * Mth.sin(t * 9F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 9F)) * e;
				tail.yRot += (0.4F * Mth.sin(t * 9F)) * e;
			}
			case Coati.ESTIRARSE -> {
				body.xRot += (0.12F) * e;
				rf.xRot += (-0.8F) * e;
				lf.xRot += (-0.8F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.35F) * e;
			}
			case Coati.OTEAR -> {
				head.xRot += (-0.4F) * e;
				body.xRot += (-0.08F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.35F)) * e;
			}
			case Coati.ERGUIRSE -> {
				body.xRot += (-0.6F) * e;
				body.y += (-2F) * e;
				head.xRot += (0.2F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.4F)) * e;
				rf.xRot += (-0.5F) * e;
				lf.xRot += (-0.5F) * e;
				tail.xRot += (0.3F) * e;
			}
			case Coati.ASEARSE -> {
				head.xRot += (0.7F + 0.1F * Mth.sin(t * 3F)) * e;
				rf.xRot += (-0.8F + 0.2F * Mth.sin(t * 3F)) * e;
				body.zRot += (0.05F) * e;
			}
			default -> {}
		}
	}
}
