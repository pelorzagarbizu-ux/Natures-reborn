package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tucán: brincos en el suelo, cabeceos con el gran pico, aleteo rápido al volar y posado tranquilo en el hombro. */
public class TucanModel extends AnimalModel {
	private final ModelPart body, tail, rw, lw, head, beak, rl, ll;

	public TucanModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); rw = p("body", "right_wing"); lw = p("body", "left_wing");
		head = p("head"); beak = p("head", "beak"); rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float vuelo = s.valor[1];
		cabezaCria(head, s, 1.3F);
		mirar(head, s, 30, 70);
		head.xRot += Mth.sin(t * 0.1F) > 0.9F ? 0.25F : 0;   // cabeceo
		rl.xRot += Mth.cos(pos * 1.2F) * 0.8F * vel; ll.xRot -= Mth.cos(pos * 1.2F) * 0.8F * vel;
		tail.xRot += Mth.sin(t * 0.12F) * 0.08F;
		if (vuelo > 0) {
			body.xRot += 0.5F * vuelo; body.y -= 1.5F * vuelo;
			float aleteo = Mth.sin(t * 1.3F);
			rw.zRot += (0.4F + aleteo * 1.1F) * vuelo; lw.zRot -= (0.4F + aleteo * 1.1F) * vuelo;
			rl.xRot += 1.1F * vuelo; ll.xRot += 1.1F * vuelo; tail.xRot -= 0.3F * vuelo;
		}
		if (s.subido || s.sentado) {   // posado: patas recogidas
			rl.y += 1.5F; ll.y += 1.5F; body.y += 1.0F; head.y += 1.0F;
		}
	}
}
