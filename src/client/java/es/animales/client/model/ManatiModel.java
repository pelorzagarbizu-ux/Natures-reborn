package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Manati;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Manatí: cuerpo gris regordete con arrugas, hocico ancho de cerdas, aletas redondeadas y cola de pala. */
public class ManatiModel extends Cetaceo4Model {

	public ManatiModel(final ModelPart root) {
		super(root);
		frec = 0.12F;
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
			case Manati.PASTAR -> {
				head.xRot += (0.5F + 0.1F * Mth.sin(t * 2F)) * e;
				body.xRot += (0.12F) * e;
				rf.xRot += (0.4F) * e;
				lf.xRot += (0.4F) * e;
			}
			case Manati.RESPIRAR -> {
				body.xRot += (-0.28F) * e;
				head.xRot += (-0.35F) * e;
				tail.xRot += (0.2F) * e;
				rf.zRot += (0.12F * Mth.sin(t * 3F)) * e;
			}
			case Manati.ESTIRARSE -> {
				body.xRot += (-0.15F) * e;
				tail.xRot += (-0.35F) * e;
				rf.zRot += (-0.7F) * e;
				lf.zRot += (0.7F) * e;
			}
			case Manati.RODAR -> {
				body.zRot += (0.9F + 0.1F * Mth.sin(t * 2F)) * e;
				rf.zRot += (-0.5F) * e;
				lf.zRot += (0.5F) * e;
			}
			case Manati.DESCANSAR -> {
				body.xRot += (0.1F) * e;
				head.xRot += (0.2F) * e;
				tail.xRot += (0.15F) * e;
				rf.zRot += (0.05F * Mth.sin(t * 2F)) * e;
			}
			case Manati.RASCARSE_ALETA -> {
				rf.xRot += (-1F + 0.3F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.15F) * e;
				body.zRot += (0.08F) * e;
			}
			default -> {}
		}
	}
}
