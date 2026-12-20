package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Kiwi;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Kiwi: duerme de día con la cabeza escondida y de noche sondea el suelo con el pico buscando gusanos. */
public class KiwiModel extends Ave4Model {

	public KiwiModel(final ModelPart root) {
		super(root);
		ritmo = 1.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float d = s.valor[2];
		if (d > 0) { head.xRot += 1.2F * d; head.y += 2F * d; body.y += 1.5F * d; rl.y += 1.5F * d; ll.y += 1.5F * d; }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Kiwi.SONDEAR -> {
				head.xRot += (0.9F + 0.18F * Mth.sin(t * 5F)) * e;
				body.xRot += (0.12F) * e;
				beak.xRot += (0.15F + 0.08F * Mth.sin(t * 5F)) * e;
			}
			case Kiwi.OLFATEAR -> {
				head.xRot += (0.4F + 0.08F * Mth.sin(t * 1.8F)) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
			}
			case Kiwi.ACICALARSE -> {
				head.yRot += (1.1F) * e;
				head.xRot += (0.7F + 0.15F * Mth.sin(t * 3F)) * e;
				body.zRot += (0.08F) * e;
			}
			case Kiwi.RASCARSE -> {
				rl.xRot += (-1F + 0.45F * Mth.sin(t * 5F)) * e;
				body.zRot += (0.12F) * e;
				head.zRot += (0.15F) * e;
			}
			case Kiwi.ALERTA -> {
				head.xRot += (-0.35F) * e;
				head.yRot += (0.7F * Mth.sin(t * 0.09F)) * e;
				body.xRot += (-0.1F) * e;
			}
			case Kiwi.SACUDIR_PLUMAS -> {
				body.zRot += (0.1F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.1F * Mth.sin(t * 6F + 1F)) * e;
			}
			default -> {}
		}
	}
}
