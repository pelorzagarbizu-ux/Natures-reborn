package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Orca: nada potente y asoma la cabeza para espiar (spy-hop). */
public class OrcaModel extends Cetaceo4Model {
	private final ModelPart boca;

	public OrcaModel(final ModelPart root) {
		super(root);
		boca = p("body", "head", "jaw");

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float e = progreso(s.especial[1], t, 60);
		if (e >= 0) { body.xRot -= 1.3F * entrada(e); boca.xRot += 0.2F * entrada(e); }   // asoma la cabeza a espiar
		float c = progreso(s.especial[2], t, 30);
		if (c >= 0) {   // coletazo en la superficie
			float k = campana(c);
			body.xRot += 0.4F * k; tail.xRot -= 1.0F * k * Mth.cos(c * Mth.PI * 2); fin.xRot -= 0.8F * k;
		}
		float caza = s.valor[1];
		if (caza > 0) {   // persiguiendo: nada más rápido y abre la boca
			tail.xRot += Mth.sin(t * 0.4F) * 0.2F * caza; boca.xRot += (0.15F + Math.max(0, Mth.sin(t * 0.3F)) * 0.25F) * caza;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) { boca.xRot += 0.7F * campana(a); }
	}
}
