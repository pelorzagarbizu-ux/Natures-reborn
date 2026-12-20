package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.CerdoHormiguero;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cerdo hormiguero: cuerpo arqueado, hocico largo tubular, orejas largas y cola gruesa. */
public class CerdoHormigueroModel extends Cuadrupedo4Model {

	public CerdoHormigueroModel(final ModelPart root) {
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
			case CerdoHormiguero.OLFATEAR -> {
				head.xRot += (0.25F + 0.12F * Mth.sin(t * 3F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
			}
			case CerdoHormiguero.CAVAR -> {
				rf.xRot += (-0.6F + 0.7F * Mth.sin(t * 6F)) * e;
				lf.xRot += (-0.6F + 0.7F * Mth.sin(t * 6F + 1.5F)) * e;
				head.xRot += (0.4F) * e;
			}
			case CerdoHormiguero.SACUDIRSE -> {
				body.zRot += (0.18F * Mth.sin(t * 9F)) * e;
				head.zRot += (0.25F * Mth.sin(t * 9F)) * e;
				tail.yRot += (0.5F * Mth.sin(t * 9F)) * e;
			}
			case CerdoHormiguero.ESTIRARSE -> {
				body.xRot += (-0.12F) * e;
				rf.xRot += (-0.8F) * e;
				lf.xRot += (-0.8F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.35F) * e;
			}
			case CerdoHormiguero.OTEAR -> {
				head.xRot += (-0.45F) * e;
				body.xRot += (-0.12F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.35F)) * e;
			}
			case CerdoHormiguero.DESCANSAR -> {
				body.y += (1F) * e;
				head.xRot += (0.3F) * e;
				tail.yRot += (0.3F + 0.15F * Mth.sin(t * 0.8F)) * e;
			}
			default -> {}
		}
	}
}
