package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Jaguar;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Jaguar: paso poderoso con los omóplatos marcados, acecho pegado al suelo, nado y mordisco con la cabeza ladeada. */
public class JaguarModel extends AnimalModel {
	private final ModelPart body, tail, tip, head, jaw, rf, lf, rh, lh;

	public JaguarModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); tip = p("body", "tail", "tail_tip"); head = p("head"); jaw = p("head", "jaw");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, ag = s.valor[0], nado = s.valor[2];
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 25, 45);
		andar(pos, vel, 1.0F, 0.75F, rf, lf, rh, lh);
		body.zRot += Mth.cos(pos * 0.375F) * 0.03F * vel;
		tail.xRot += Mth.sin(t * 0.08F) * 0.1F; tail.yRot += Mth.sin(t * 0.06F) * 0.2F;
		tip.xRot -= Mth.sin(t * 0.1F) * 0.4F;
		if (ag > 0) {
			body.y += 3F * ag; head.y += 3.5F * ag; head.xRot -= 0.15F * ag;
			rf.y += 2F * ag; lf.y += 2F * ag; rh.xRot += 0.5F * ag; lh.xRot += 0.5F * ag; tip.xRot += Mth.sin(t * 0.5F) * 0.4F * ag;
		}
		if (nado > 0) {
			body.y += 3F * nado; head.xRot -= 0.4F * nado;
			rf.xRot += Mth.sin(t * 0.4F) * 0.8F * nado; lf.xRot -= Mth.sin(t * 0.4F) * 0.8F * nado;
			tail.xRot += 0.9F * nado;
		}
		float g = progreso(s.ataque, t, 9);
		if (g >= 0) {
			float c = campana(g);
			head.zRot += 0.4F * c; head.xRot += 0.3F * c; jaw.xRot += 0.9F * c;
			rf.xRot -= 1.2F * c; lf.xRot -= 1.0F * c;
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
			case Jaguar.PESCAR -> {
				head.xRot += (0.8F) * e;
				head.y += (3F) * e;
				head.z += (-1.5F) * e;
				body.xRot += (0.12F) * e;
				rf.xRot += (-0.9F + 0.9F * Mth.sin(t * 1.5F)) * e;
				rf.y += (-0.8F) * e;
				jaw.xRot += (0.15F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
			}
			case Jaguar.OLFATEAR -> {
				head.xRot += (0.6F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (2F) * e;
				head.yRot += (0.7F * Mth.sin(t * 0.14F)) * e;
				body.xRot += (0.05F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
				tip.xRot += (0.3F * Mth.sin(t * 0.8F)) * e;
			}
			case Jaguar.ESTIRARSE -> {
				body.xRot += (0.3F) * e;
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				rf.y += (3F) * e;
				lf.y += (3F) * e;
				head.xRot += (-0.5F) * e;
				tail.xRot += (-0.6F) * e;
				jaw.xRot += (0.5F) * e;
				rh.xRot += (0.1F) * e;
				lh.xRot += (0.1F) * e;
			}
			case Jaguar.TUMBARSE -> {
				body.y += (7.5F) * e;
				head.y += (7F) * e;
				rf.y += (8F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (8F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (8F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (8F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (-0.1F) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 0.25F)) * e;
			}
			case Jaguar.LAMERSE -> {
				rf.xRot += (-1.35F + 0.1F * Mth.sin(t * 2F)) * e;
				rf.y += (-1.5F) * e;
				head.xRot += (0.6F + 0.12F * Mth.sin(t * 2F)) * e;
				head.yRot += (-0.5F) * e;
				body.zRot += (0.05F) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
			}
			case Jaguar.OTEAR -> {
				head.xRot += (-0.28F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.4F)) * e;
				body.xRot += (-0.04F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
			}
			default -> {}
		}
	}
}
