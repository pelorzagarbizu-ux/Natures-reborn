package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Cisne;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cisne: si se enfada arquea las alas hacia arriba y echa el cuello atrás bufando. */
public class CisneModel extends Ave4Model {

	public CisneModel(final ModelPart root) {
		super(root);
		ritmo = 0.8F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float e = s.agresivo ? 1F : s.valor[2];
		if (e > 0) {
			rw.zRot += 0.9F * e; lw.zRot -= 0.9F * e; rw.yRot -= 0.3F * e; lw.yRot += 0.3F * e;
			neck.xRot -= 0.5F * e; head.xRot += 0.9F * e;
		}
		neck.xRot += Mth.sin(t * 0.05F) * 0.05F;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Cisne.ZAMBULLIR_CABEZA -> {
				neck.xRot += (1.1F) * e;
				head.xRot += (0.7F) * e;
				body.xRot += (0.15F) * e;
				tail.xRot += (-0.2F) * e;
			}
			case Cisne.ALISARSE -> {
				neck.xRot += (0.5F) * e;
				neck.yRot += (1F) * e;
				head.xRot += (0.6F + 0.15F * Mth.sin(t * 3F)) * e;
				rw.zRot += (0.15F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Cisne.SACUDIR_PLUMAS -> {
				body.zRot += (0.08F * Mth.sin(t * 6F)) * e;
				rw.zRot += (0.2F + 0.15F * Mth.sin(t * 6F)) * e;
				lw.zRot += (-0.2F + -0.15F * Mth.sin(t * 6F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 5F)) * e;
			}
			case Cisne.ALETEAR_DE_PIE -> {
				rw.zRot += (0.7F + 0.8F * Mth.sin(t * 7F)) * e;
				lw.zRot += (-0.7F + -0.8F * Mth.sin(t * 7F)) * e;
				neck.xRot += (-0.3F) * e;
				body.xRot += (-0.15F) * e;
			}
			case Cisne.ARQUEAR_CUELLO -> {
				neck.xRot += (-0.35F) * e;
				head.xRot += (0.4F) * e;
				rw.zRot += (0.35F) * e;
				lw.zRot += (-0.35F) * e;
			}
			case Cisne.MIRAR_AL_LADO -> {
				head.yRot += (0.9F * Mth.sin(t * 0.7F)) * e;
				neck.zRot += (0.12F * Mth.sin(t * 0.7F)) * e;
			}
			default -> {}
		}
	}
}
