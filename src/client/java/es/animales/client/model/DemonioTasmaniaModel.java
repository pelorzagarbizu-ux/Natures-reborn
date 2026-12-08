package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Demonio de Tasmania: abre la boca de par en par y chilla sacudiendo la cabeza. */
public class DemonioTasmaniaModel extends Cuadrupedo4Model {

	public DemonioTasmaniaModel(final ModelPart root) {
		super(root);
		ritmo = 1.1F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 30);
		if (c >= 0) {
			float e = entrada(c);
			jaw.xRot += 0.9F * e; head.xRot -= 0.4F * e; head.zRot += Mth.sin(t * 1.5F) * 0.2F * e;
			re.xRot -= 0.4F * e; le.xRot -= 0.4F * e;
		}
	}
}
