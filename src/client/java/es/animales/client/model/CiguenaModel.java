package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Ciguena;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cigüeña: crotora echando la cabeza atrás y castañeteando el pico. */
public class CiguenaModel extends Ave4Model {

	public CiguenaModel(final ModelPart root) {
		super(root);
		ritmo = 0.7F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[2], t, 50);
		if (c >= 0) {
			float e = entrada(c);
			neck.xRot -= 1.6F * e; head.xRot -= 0.9F * e; beak.xRot += Mth.sin(t * 3F) * 0.12F * e;
			rw.zRot += 0.2F * e; lw.zRot -= 0.2F * e;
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
			case Ciguena.ALISARSE -> {
				neck.xRot += (0.45F) * e;
				neck.yRot += (0.9F) * e;
				head.xRot += (0.5F + 0.15F * Mth.sin(t * 3F)) * e;
				rw.zRot += (0.15F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Ciguena.ESTIRAR_ALAS -> {
				rw.zRot += (1.2F + 0.08F * Mth.sin(t * 1F)) * e;
				lw.zRot += (-1.2F + -0.08F * Mth.sin(t * 1F)) * e;
				neck.xRot += (-0.4F) * e;
				body.xRot += (-0.1F) * e;
			}
			case Ciguena.SACUDIR_PLUMAS -> {
				body.zRot += (0.08F * Mth.sin(t * 6F)) * e;
				rw.zRot += (0.2F + 0.15F * Mth.sin(t * 6F)) * e;
				lw.zRot += (-0.2F + -0.15F * Mth.sin(t * 6F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 5F)) * e;
			}
			case Ciguena.UNA_PATA -> {
				rl.xRot += (1.3F) * e;
				neck.xRot += (0.25F) * e;
				head.yRot += (0.2F * Mth.sin(t * 0.5F)) * e;
			}
			case Ciguena.MIRAR_AL_LADO -> {
				head.yRot += (0.9F * Mth.sin(t * 0.7F)) * e;
				neck.zRot += (0.12F * Mth.sin(t * 0.7F)) * e;
			}
			case Ciguena.RASCARSE -> {
				rl.xRot += (0.8F + 0.35F * Mth.sin(t * 4F)) * e;
				head.zRot += (0.2F) * e;
				neck.xRot += (0.3F) * e;
			}
			default -> {}
		}
	}
}
