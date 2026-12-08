package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Lémur: cola anillada en alto, toma el sol con los brazos abiertos y se desplaza dando saltitos de lado. */
public class LemurModel extends Primate4Model {

	public LemurModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		tail.xRot -= 0.3F + Mth.sin(t * 0.1F) * 0.15F;
		float sol = progreso(s.especial[1], t, 160);
		if (sol >= 0) {
			float e = entrada(sol);
			body.y += 4F * e; body.xRot -= 0.9F * e; head.y += 3F * e; head.xRot -= 0.4F * e;
			ra.zRot += 1.2F * e; la.zRot -= 1.2F * e; ra.y += 2F * e; la.y += 2F * e;
			rl.xRot -= 1.5F * e; ll.xRot -= 1.5F * e; rl.zRot += 0.4F * e; ll.zRot -= 0.4F * e; rl.y += 3F * e; ll.y += 3F * e;
		}
		float lado = s.valor[1];
		if (lado > 0) {   // saltitos de lado, brazos arriba
			float b = Math.abs(Mth.sin(t * 0.6F));
			body.y -= 3F * b * lado; head.y -= 3F * b * lado; rl.y -= 3F * b * lado; ll.y -= 3F * b * lado;
			ra.y -= 3F * b * lado; la.y -= 3F * b * lado;
			body.xRot -= 0.9F * lado; ra.xRot -= 2.4F * lado; la.xRot -= 2.4F * lado;
		}
	}
}
