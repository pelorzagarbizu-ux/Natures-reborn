package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ñu: pasta en manada y sacude la cabeza con la barba al viento. */
public class NuModel extends Cuadrupedo4Model {

	public NuModel(final ModelPart root) {
		super(root);
		topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float g = progreso(s.especial[1], t, 20);
		if (g >= 0) { head.zRot += Mth.sin(g * 18F) * 0.4F * campana(g); neck.yRot += Mth.sin(g * 12F) * 0.2F * campana(g); }
		if (s.valor[1] > 0) { neck.xRot += 0.2F * s.valor[1]; }
	}
}
