package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.SapoPartero;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Sapo partero: robusto, de piel verrugosa, con los huevos enrollados en las patas traseras. */
public class SapoParteroModel extends Cuadrupedo4Model {

	public SapoParteroModel(final ModelPart root) {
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
			case SapoPartero.PITAR -> {
				head.xRot += (-0.25F + 0.15F * Mth.sin(t * 2.6F)) * e;
				body.y += (0.25F * Mth.sin(t * 2.6F)) * e;
			}
			case SapoPartero.HINCHARSE -> {
				body.y += (0.5F * Mth.sin(t * 1.4F)) * e;
				head.xRot += (0.1F + 0.08F * Mth.sin(t * 1.4F)) * e;
			}
			case SapoPartero.OTEAR -> {
				head.xRot += (-0.4F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.4F)) * e;
			}
			case SapoPartero.REVISAR_HUEVOS -> {
				head.yRot += (0.9F) * e;
				head.xRot += (0.35F) * e;
				rh.xRot += (0.3F) * e;
			}
			case SapoPartero.ESTIRAR_PATAS -> {
				rh.xRot += (1F) * e;
				lh.xRot += (1F) * e;
				body.xRot += (-0.1F) * e;
			}
			case SapoPartero.DESCANSAR -> {
				body.y += (1F) * e;
				head.xRot += (0.3F) * e;
			}
			default -> {}
		}
	}
}
