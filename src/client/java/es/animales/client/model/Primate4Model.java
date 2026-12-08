package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Base de los primates: andar a cuatro patas apoyando los nudillos, rascarse (especial 0), sentarse y golpear. */
public class Primate4Model extends AnimalModel {
	protected final ModelPart body, head, ra, la, rl, ll, tail, re, le;

	public Primate4Model(final ModelPart root) {
		super(root);
		body = p("body"); head = p("head"); ra = p("right_arm"); la = p("left_arm"); rl = p("right_leg"); ll = p("left_leg");
		tail = op("body", "tail"); re = op("head", "right_ear"); le = op("head", "left_ear");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.35F);
		mirar(head, s, 30, 60);
		float a = Mth.cos(pos * 0.7F) * 0.9F * vel;
		ra.xRot += a; ll.xRot += a; la.xRot -= a; rl.xRot -= a;
		body.zRot += Mth.cos(pos * 0.7F) * 0.06F * vel;
		ra.zRot += 0.08F + Mth.sin(t * 0.07F) * 0.03F; la.zRot -= 0.08F + Mth.sin(t * 0.07F) * 0.03F;
		body.xRot += Mth.sin(t * 0.08F) * 0.02F;   // respira
		if (tail != null) {
			tail.yRot += Mth.sin(t * 0.1F) * 0.2F;
		}
		float r = progreso(s.especial[0], t, 50);
		if (r >= 0) {   // se rasca la cabeza
			float e = entrada(r);
			ra.xRot -= 2.6F * e; ra.zRot -= 0.5F * e; ra.yRot += Mth.sin(t * 1.5F) * 0.2F * e;
			head.zRot += 0.25F * e;
		}
		if (s.sentado) {
			body.y += 4F; body.xRot -= 0.35F; head.y += 4F;
			rl.xRot -= 1.4F; ll.xRot -= 1.4F; rl.y += 3F; ll.y += 3F; ra.y += 4F; la.y += 4F;
			ra.xRot -= 0.5F; la.xRot -= 0.5F;
		}
		float g = progreso(s.ataque, t, 10);
		if (g >= 0) {
			float c = campana(g);
			ra.xRot -= 2.2F * c; la.xRot -= 2.2F * c; body.xRot -= 0.2F * c;
		}
		this.extra(s, t);
	}

	protected void extra(final AnimalRenderState s, final float t) {}
}
