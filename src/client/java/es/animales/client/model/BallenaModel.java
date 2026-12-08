package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ballena jorobada: ondula despacio, mueve sus aletas larguísimas y salta fuera del agua. */
public class BallenaModel extends Cetaceo4Model {

	public BallenaModel(final ModelPart root) {
		super(root);
		frec = 0.08F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		rf.zRot += Mth.sin(t * 0.05F) * 0.3F; lf.zRot -= Mth.sin(t * 0.05F) * 0.3F;
		float g = progreso(s.especial[2], t, 60);
		if (g >= 0) {   // coletazo: cabeza abajo, cola arriba y golpe al agua
			float e = entrada(g);
			body.xRot += 0.9F * e; tail.xRot -= (0.6F + Mth.sin(g * Mth.PI * 3) * 0.6F) * e; fin.xRot -= 0.5F * e;
		}
		float al = progreso(s.especial[0], t, 40);
		if (al < 0 && Mth.sin(t * 0.01F) > 0.95F) {   // de vez en cuando se pone de lado y saluda con la aleta
			body.zRot += 1.2F; rf.zRot -= 1.0F + Mth.sin(t * 0.15F) * 0.5F;
		}
		float c = progreso(s.especial[1], t, 100);
		if (c >= 0) { head.xRot += Mth.sin(t * 0.1F) * 0.05F * entrada(c); tail.xRot -= 0.3F * entrada(c); }
	}
}
