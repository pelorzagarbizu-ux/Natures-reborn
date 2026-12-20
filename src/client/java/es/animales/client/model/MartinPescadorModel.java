package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.MartinPescador;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Martín pescador: se lanza en picado al agua con las alas pegadas. */
public class MartinPescadorModel extends Ave4Model {

	public MartinPescadorModel(final ModelPart root) {
		super(root);
		aleteo = 1.8F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float p = s.valor[2];
		if (p > 0) {
			body.xRot += 1.2F * p; rw.zRot = 0.1F; lw.zRot = -0.1F; rw.yRot -= 0.4F * p; lw.yRot += 0.4F * p;
			head.xRot += 0.6F * p;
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
			case MartinPescador.CABECEAR -> {
				head.xRot += (0.2F + 0.35F * Mth.sin(t * 3F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 3F)) * e;
			}
			case MartinPescador.MIRAR_AL_AGUA -> {
				body.xRot += (0.25F) * e;
				head.xRot += (0.7F) * e;
				head.yRot += (0.1F * Mth.sin(t * 1F)) * e;
			}
			case MartinPescador.ALISARSE -> {
				head.xRot += (0.5F) * e;
				head.yRot += (0.9F) * e;
				rw.zRot += (0.15F + 0.08F * Mth.sin(t * 4F)) * e;
			}
			case MartinPescador.SACUDIR_PLUMAS -> {
				body.zRot += (0.12F * Mth.sin(t * 9F)) * e;
				rw.zRot += (0.2F + 0.15F * Mth.sin(t * 9F)) * e;
				lw.zRot += (-0.2F + -0.15F * Mth.sin(t * 9F)) * e;
				tail.xRot += (0.25F * Mth.sin(t * 7F)) * e;
			}
			case MartinPescador.ESTIRAR_ALA -> {
				rw.zRot += (1.1F + 0.05F * Mth.sin(t * 1F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (-0.1F) * e;
			}
			case MartinPescador.RASCARSE -> {
				rl.xRot += (-1.2F + 0.5F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.25F) * e;
			}
			default -> {}
		}
	}
}
