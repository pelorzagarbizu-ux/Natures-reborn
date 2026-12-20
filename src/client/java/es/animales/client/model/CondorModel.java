package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Condor;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cóndor: planea en círculos con las alas extendidas casi sin aletear. */
public class CondorModel extends Ave4Model {

	public CondorModel(final ModelPart root) {
		super(root);
		aleteo = 0.2F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float v = s.valor[1];
		if (v > 0) {
			rw.zRot -= Mth.sin(t * aleteo) * 0.8F * v - 0.2F * v; lw.zRot += Mth.sin(t * aleteo) * 0.8F * v - 0.2F * v;
			body.zRot += Mth.sin(t * 0.03F) * 0.25F * v;   // inclinación al girar
			tail.xRot -= 0.2F * v;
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
			case Condor.ESTIRAR_ALAS -> {
				rw.zRot += (1.35F + 0.05F * Mth.sin(t * 1F)) * e;
				lw.zRot += (-1.35F + -0.05F * Mth.sin(t * 1F)) * e;
				neck.xRot += (-0.3F) * e;
				body.xRot += (-0.1F) * e;
			}
			case Condor.ALISARSE -> {
				neck.xRot += (0.45F) * e;
				neck.yRot += (0.9F) * e;
				head.xRot += (0.5F + 0.15F * Mth.sin(t * 3F)) * e;
				rw.zRot += (0.15F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Condor.SACUDIR_PLUMAS -> {
				body.zRot += (0.08F * Mth.sin(t * 6F)) * e;
				rw.zRot += (0.2F + 0.15F * Mth.sin(t * 6F)) * e;
				lw.zRot += (-0.2F + -0.15F * Mth.sin(t * 6F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 5F)) * e;
			}
			case Condor.MIRAR_AL_LADO -> {
				head.yRot += (0.9F * Mth.sin(t * 0.7F)) * e;
				neck.zRot += (0.12F * Mth.sin(t * 0.7F)) * e;
			}
			case Condor.OLISQUEAR_SUELO -> {
				neck.xRot += (0.7F) * e;
				head.xRot += (0.4F + 0.12F * Mth.sin(t * 2.5F)) * e;
				body.xRot += (0.08F) * e;
			}
			case Condor.RASCARSE -> {
				rl.xRot += (-1F + 0.45F * Mth.sin(t * 4F)) * e;
				body.zRot += (0.1F) * e;
				head.zRot += (0.2F) * e;
			}
			default -> {}
		}
	}
}
