package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/**
 * Base de las aves de la cuarta tanda: paso de ave con balanceo de cabeza, alas plegadas que se sacuden,
 * vuelo (valor[1]), picoteo (especial 0) y acicalarse (especial 1). Cada especie añade lo suyo en extra().
 */
public class Ave4Model extends AnimalModel {
	protected final ModelPart body, head, beak, rw, lw, tail, rl, ll, neck;
	protected float aleteo = 0.55F, ritmo = 1.2F, envergadura = 1.6F;

	public Ave4Model(final ModelPart root) {
		super(root);
		body = p("body"); rw = p("body", "right_wing"); lw = p("body", "left_wing"); tail = p("body", "tail");
		neck = op("neck");
		head = neck != null ? p("neck", "head") : p("head");
		beak = neck != null ? p("neck", "head", "beak") : p("head", "beak");
		rl = p("right_leg"); ll = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, vuelo = s.valor[1];
		cabezaCria(head, s, 1.5F);
		mirar(head, s, 30, 60);
		float paso = Mth.cos(pos * ritmo) * 0.9F * vel * (1 - vuelo);
		rl.xRot += paso; ll.xRot -= paso;
		body.zRot += Mth.cos(pos * ritmo) * 0.07F * vel * (1 - vuelo);   // se balancea al andar
		tail.yRot += Mth.sin(pos * ritmo) * 0.2F * vel * (1 - vuelo);
		rl.y -= Math.max(0F, Mth.cos(pos * ritmo)) * 0.5F * vel * (1 - vuelo);
		ll.y -= Math.max(0F, -Mth.cos(pos * ritmo)) * 0.5F * vel * (1 - vuelo);
		(neck != null ? neck : head).z -= Mth.sin(pos * ritmo * 2) * 0.6F * vel;   // cabeceo al andar
		tail.xRot += Mth.sin(t * 0.09F) * 0.05F;
		if (Mth.sin(t * 0.05F) > 0.97F) {   // se sacude
			rw.zRot += Mth.sin(t * 3F) * 0.25F; lw.zRot -= Mth.sin(t * 3F) * 0.25F;
		}
		volar(s, vuelo, body, neck != null ? neck : head, rw, lw, tail, rl, ll, aleteo, envergadura);
		float g = progreso(s.especial[0], t, 30);
		if (g >= 0) {   // picotea el suelo
			float e = entrada(g);
			(neck != null ? neck : head).xRot += 0.9F * e;
			head.xRot += (0.3F + Math.abs(Mth.sin(t * 1.4F)) * 0.4F) * e;
		}
		float c = progreso(s.especial[1], t, 40);
		if (c >= 0) {   // se acicala bajo el ala
			float e = entrada(c);
			head.yRot += 1.4F * e; head.xRot += 0.6F * e + Mth.sin(t * 1.6F) * 0.1F * e;
			rw.zRot += 0.3F * e;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float k = campana(a);
			head.xRot += 0.7F * k; rw.zRot += 0.7F * k; lw.zRot -= 0.7F * k;
		}
		if (s.sentado) {
			body.y += 2.5F; rl.y += 2.5F; ll.y += 2.5F; head.y += 2.5F;
			rl.xRot -= 0.6F; ll.xRot -= 0.6F;
			if (neck != null) neck.y += 2.5F;
		}
		this.extra(s, t);
	}

	protected void extra(final AnimalRenderState s, final float t) {}
}
