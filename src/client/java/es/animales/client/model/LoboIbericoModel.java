package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Lobo ibérico: aúlla de noche con el hocico al cielo; enfadado agacha la cabeza y pega las orejas. */
public class LoboIbericoModel extends Cuadrupedo4Model {

	public LoboIbericoModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float a = progreso(s.especial[1], t, 80);
		if (a >= 0) {
			float e = entrada(a);
			head.xRot -= 1.0F * e; jaw.xRot += (0.3F + Mth.sin(t * 0.2F) * 0.1F) * e; body.xRot -= 0.15F * e;
			rh.xRot -= 0.8F * e; lh.xRot -= 0.8F * e; body.y += 1.5F * e;
		}
		if (s.agresivo) {
			head.xRot += 0.3F; head.y += 1F; re.zRot += 0.5F; le.zRot -= 0.5F; re.xRot += 0.5F; le.xRot += 0.5F; tail.xRot -= 0.3F;
			jaw.xRot += Math.max(0, Mth.sin(t * 0.3F)) * 0.15F;
		}
	}
}
