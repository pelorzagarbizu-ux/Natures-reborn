package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Base de los cetáceos: nadan ondulando la cola arriba y abajo, aletas que reman y salto fuera del agua (especial 0). */
public class Cetaceo4Model extends AnimalModel {
	protected final ModelPart body, head, tail, fin, rf, lf;
	protected float frec = 0.18F;

	public Cetaceo4Model(final ModelPart root) {
		super(root);
		body = p("body"); head = p("body", "head"); tail = p("body", "tail"); fin = p("body", "tail", "tail_fin");
		rf = p("body", "right_fin"); lf = p("body", "left_fin");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, vel = Math.min(1F, s.walkAnimationSpeed * 2 + 0.25F);
		cabezaCria(head, s, 1.3F);
		body.xRot += s.xRot * Mth.DEG_TO_RAD;
		float o = Mth.sin(t * frec);
		tail.xRot += o * 0.25F * vel; fin.xRot += Mth.sin(t * frec - 0.8F) * 0.35F * vel;
		body.xRot += Mth.sin(t * frec + 1.5F) * 0.03F * vel;
		rf.zRot += Mth.sin(t * frec * 0.5F) * 0.2F; lf.zRot -= Mth.sin(t * frec * 0.5F) * 0.2F;
		rf.xRot += 0.2F; lf.xRot += 0.2F;
		float g = progreso(s.especial[0], t, 40);
		if (g >= 0) {   // salto: se arquea y luego cae de lado
			body.xRot -= 0.9F * Mth.sin(g * Mth.PI) - 0.6F * g;
			body.zRot += 1.2F * Math.max(0, g - 0.5F);
			rf.zRot -= 0.6F * campana(g); lf.zRot += 0.6F * campana(g);
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			head.xRot -= 0.3F * campana(a); tail.xRot += 0.5F * campana(a);
		}
		this.extra(s, t);
	}

	protected void extra(final AnimalRenderState s, final float t) {}
}
