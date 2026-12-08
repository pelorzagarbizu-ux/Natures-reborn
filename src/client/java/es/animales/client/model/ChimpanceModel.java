package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Chimpancé: lanza cosas con el brazo, pesca termitas con un palo y tamborilea el suelo. */
public class ChimpanceModel extends Primate4Model {
	private final ModelPart palo;

	public ChimpanceModel(final ModelPart root) {
		super(root);
		palo = p("left_arm", "stick");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float l = progreso(s.especial[1], t, 16);
		if (l >= 0) {   // lanza
			float e = l < 0.6F ? l / 0.6F : 1 - (l - 0.6F) / 0.4F * 1.5F;
			ra.xRot -= 3.0F * Mth.clamp(e, -0.5F, 1F); body.yRot += 0.3F * e;
		}
		float p = progreso(s.especial[2], t, 120);
		palo.visible = p >= 0;
		if (p >= 0) {   // pesca termitas: sentado, mete y saca el palo
			float e = entrada(p);
			body.y += 4F * e; body.xRot -= 0.3F * e; head.y += 4F * e; head.xRot += 0.4F * e;
			rl.xRot -= 1.4F * e; ll.xRot -= 1.4F * e; rl.y += 3F * e; ll.y += 3F * e; ra.y += 4F * e; la.y += 4F * e;
			la.xRot -= (0.9F + Mth.sin(t * 0.25F) * 0.35F) * e;
			ra.xRot -= (0.6F + Math.max(0, Mth.sin(t * 0.25F + 3)) * 1.2F) * e;   // se lleva el palo a la boca
		}
	}
}
