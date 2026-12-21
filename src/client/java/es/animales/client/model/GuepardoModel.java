package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Guepardo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Guepardo: paso elástico, galope desbocado en el esprint (espalda que se encoge y se estira), jadeo tumbado. */
public class GuepardoModel extends AnimalModel {
	private final ModelPart body, tail, tip, head, jaw, rf, lf, rh, lh;

	public GuepardoModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); tip = p("body", "tail", "tail_tip"); head = p("head"); jaw = p("head", "jaw");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		float agot = s.valor[1], sprint = s.valor[2], ag = s.valor[0];
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 25, 45);
		if (sprint > 0.3F) {   // galope: delanteras juntas, traseras juntas
			float g = Mth.cos(pos * 0.9F) * 1.3F * vel;
			rf.xRot += g; lf.xRot += g * 0.85F; rh.xRot -= g; lh.xRot -= g * 0.85F;
			body.xRot += Mth.sin(pos * 0.9F) * 0.15F * vel; body.yScale = 1.0F;
			tail.xRot += 0.9F; tip.xRot += Mth.sin(t * 0.8F) * 0.3F;
		} else {
			andar(pos, vel, 1.0F, 0.85F, rf, lf, rh, lh);
			tail.yRot += Mth.sin(t * 0.1F) * 0.3F;
			tip.xRot -= Mth.sin(t * 0.1F) * 0.4F;
		}
		if (ag > 0) {
			body.y += 2.5F * ag; head.y += 3F * ag; rf.y += 1.5F * ag; lf.y += 1.5F * ag;
			rh.xRot += 0.4F * ag; lh.xRot += 0.4F * ag; tail.xRot += 0.5F * ag;
		}
		if (agot > 0) {   // tumbado jadeando
			body.y += 4.5F * agot; head.y += 4F * agot; body.yRot += 0.08F * agot;
			rf.xRot -= 1.5F * agot; lf.xRot -= 1.5F * agot; rf.y += 4F * agot; lf.y += 4F * agot;
			rh.xRot += 1.5F * agot; lh.xRot += 1.5F * agot; rh.y += 4F * agot; lh.y += 4F * agot;
			jaw.xRot += (0.4F + Mth.sin(t * 1.4F) * 0.15F) * agot;
			body.yScale = 1.0F + Mth.sin(t * 1.4F) * 0.04F * agot;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float c = campana(a);
			rf.xRot -= 1.4F * c; lf.xRot -= 1.4F * c; jaw.xRot += 0.6F * c;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Guepardo.SENTARSE -> {
				body.xRot += (-0.6F) * e;
				body.y += (2F) * e;
				head.y += (-4.2F) * e;
				head.z += (1.4F) * e;
				head.xRot += (0F) * e;
				head.yRot += (0.7F * Mth.sin(t * 0.07F)) * e;
				rf.y += (-3.4F) * e;
				lf.y += (-3.4F) * e;
				rf.yScale += (0.38F) * e;
				lf.yScale += (0.38F) * e;
				rf.z += (1.5F) * e;
				lf.z += (1.5F) * e;
				rh.y += (3F) * e;
				lh.y += (3F) * e;
				rh.xRot += (-1.2F) * e;
				lh.xRot += (-1.2F) * e;
				tail.xRot += (0.5F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.2F)) * e;
			}
			case Guepardo.CHIRRIAR -> {
				head.xRot += (-0.35F) * e;
				head.y += (-1F) * e;
				jaw.xRot += (0.3F + 0.2F * Mth.sin(t * 2.6F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.2F)) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
			}
			case Guepardo.TUMBARSE -> {
				body.y += (6.5F) * e;
				head.y += (6F) * e;
				rf.y += (7F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (7F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (7F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (7F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (-0.2F) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.25F)) * e;
			}
			case Guepardo.REVOLCARSE -> {
				body.y += (6.5F) * e;
				head.y += (6F) * e;
				rf.y += (7F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (7F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (7F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (7F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				rf.xRot += (0.5F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 0.45F + 2F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 0.4F)) * e;
				float ang = (1.3F + 0.9F * Mth.sin(t * 0.22F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			case Guepardo.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Guepardo.LAMERSE -> {
				rf.xRot += (-1.35F + 0.1F * Mth.sin(t * 2F)) * e;
				rf.y += (-1.5F) * e;
				head.xRot += (0.6F + 0.12F * Mth.sin(t * 2F)) * e;
				head.yRot += (-0.5F) * e;
				body.zRot += (0.05F) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
