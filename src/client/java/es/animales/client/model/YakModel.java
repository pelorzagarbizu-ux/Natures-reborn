package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Yak: paso pesado; con jinete levanta la cabeza. */
public class YakModel extends Cuadrupedo4Model {
	private final ModelPart alforjas;

	public YakModel(final ModelPart root) {
		super(root);
		alforjas = p("body", "bags");
		ritmo = 0.6F; amp = 0.8F; topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		alforjas.visible = s.valor[1] > 0.5F;
		if (s.valor[2] > 0) { head.xRot -= 0.25F; }
		float sac = progreso(s.especial[1], t, 24);
		if (sac >= 0) {   // se sacude la nieve de encima
			float e = campana(sac);
			body.zRot += Mth.sin(t * 2.2F) * 0.12F * e; head.zRot += Mth.sin(t * 2.2F + 1) * 0.3F * e; tail.zRot += Mth.sin(t * 2F) * 0.6F * e;
		}
		float res = progreso(s.especial[2], t, 30);
		if (res >= 0) { head.xRot -= 0.3F * campana(res); }   // resopla
		tail.zRot += Mth.sin(t * 0.12F) * 0.2F;
	}
}
