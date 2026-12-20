package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Colibri;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Colibrí: alas tan rápidas que se ven borrosas; se queda quieto en el aire delante de las flores. */
public class ColibriModel extends Ave4Model {

	public ColibriModel(final ModelPart root) {
		super(root);
		aleteo = 3.1F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float v = s.valor[1];
		body.xRot -= 0.4F * v; head.xRot += 0.2F * v;
		body.y += Mth.sin(t * 0.3F) * 0.5F * v;
		tail.xRot += Mth.sin(t * 0.4F) * 0.1F * v;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Colibri.MIRAR_RAPIDO -> {
				head.yRot += (0.8F * Mth.sin(t * 3.5F)) * e;
				head.xRot += (0.1F * Mth.sin(t * 2F)) * e;
			}
			case Colibri.ALISARSE -> {
				head.xRot += (0.6F) * e;
				head.yRot += (0.9F) * e;
				rw.zRot += (0.15F + 0.08F * Mth.sin(t * 4F)) * e;
			}
			case Colibri.SACUDIR_PLUMAS -> {
				body.zRot += (0.12F * Mth.sin(t * 9F)) * e;
				rw.zRot += (0.2F + 0.15F * Mth.sin(t * 9F)) * e;
				lw.zRot += (-0.2F + -0.15F * Mth.sin(t * 9F)) * e;
			}
			case Colibri.ESTIRAR_ALA -> {
				rw.zRot += (1.1F + 0.05F * Mth.sin(t * 1F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (-0.1F) * e;
			}
			case Colibri.LIMPIAR_PICO -> {
				head.yRot += (0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.3F) * e;
			}
			case Colibri.RASCARSE -> {
				rl.xRot += (-1.2F + 0.5F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.25F) * e;
			}
			default -> {}
		}
	}
}
