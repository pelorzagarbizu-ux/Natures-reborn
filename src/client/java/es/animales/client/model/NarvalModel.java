package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Narval: se gira panza arriba y cruza los colmillos con otros narvales. */
public class NarvalModel extends Cetaceo4Model {
	private final ModelPart colmillo;

	public NarvalModel(final ModelPart root) {
		super(root);
		colmillo = p("body", "head", "tusk");
		frec = 0.22F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 50);
		if (c >= 0) { body.zRot += Mth.PI * entrada(c); }
		float x = progreso(s.especial[2], t, 50);
		if (x >= 0) {   // cruza colmillos con otro narval
			float e = entrada(x);
			head.yRot += Mth.sin(t * 0.5F) * 0.35F * e; head.xRot -= 0.25F * e; body.xRot -= 0.3F * e;
		}
		head.yRot += Mth.sin(t * 0.06F) * 0.05F;
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) { head.xRot -= 0.4F * campana(a); body.xRot -= 0.2F * campana(a); }
	}
}
