package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Búho: gira la cabeza casi del todo, penachos que se mueven, aleteo amplio y silencioso, y duerme de día. */
public class BuhoModel extends AnimalModel {
	private final ModelPart body, head, rt, lt, rw, lw, tail, rl, ll;

	public BuhoModel(final ModelPart root) {
		super(root);
		body = p("body"); head = p("head"); rt = p("head", "right_tuft"); lt = p("head", "left_tuft");
		rw = p("body", "right_wing"); lw = p("body", "left_wing"); tail = p("body", "tail"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, vuelo = s.valor[1], dormido = s.valor[2];
		cabezaCria(head, s, 1.2F);
		head.xRot += Mth.clamp(s.xRot, -30, 30) * Mth.DEG_TO_RAD;
		head.yRot += Mth.clamp(s.yRot, -80, 80) * Mth.DEG_TO_RAD;
		// de vez en cuando gira la cabeza muy hacia atrás
		float giro = Mth.sin(t * 0.03F);
		if (giro > 0.8F && dormido < 0.5F) {
			head.yRot += (giro - 0.8F) * 12F;
		}
		rt.zRot -= Mth.sin(t * 0.05F) * 0.1F; lt.zRot += Mth.sin(t * 0.05F) * 0.1F;
		rl.xRot += Mth.cos(pos * 1.2F) * 0.8F * vel; ll.xRot -= Mth.cos(pos * 1.2F) * 0.8F * vel;
		if (vuelo > 0) {
			body.xRot += 0.9F * vuelo; head.xRot -= 0.6F * vuelo;
			float al = Mth.sin(t * 0.5F);
			rw.zRot += (0.6F + al * 1.0F) * vuelo; lw.zRot -= (0.6F + al * 1.0F) * vuelo;
			rl.xRot += 0.9F * vuelo; ll.xRot += 0.9F * vuelo;
		}
		if (dormido > 0) {   // hundido y esponjado
			head.y += 1.2F * dormido; head.xRot += 0.2F * dormido;
			body.xScale = 1.0F + 0.1F * dormido; body.zScale = 1.0F + 0.1F * dormido;
			rt.zRot += 0.4F * dormido; lt.zRot -= 0.4F * dormido;
		}
	}
}
