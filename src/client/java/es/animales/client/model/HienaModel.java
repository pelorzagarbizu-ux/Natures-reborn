package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Hiena;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Hiena: andar desgarbado con la grupa caída, crin que se eriza al atacar, cabeza baja y risa con la boca abierta. */
public class HienaModel extends AnimalModel {
	private final ModelPart body, mane, tail, head, jaw, re, le, rf, lf, rh, lh;

	public HienaModel(final ModelPart root) {
		super(root);
		body = p("body"); mane = p("body", "mane"); tail = p("body", "tail"); head = p("head"); jaw = p("head", "jaw");
		re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 20, 45);
		head.xRot += 0.15F;   // siempre algo cabizbaja
		andar(pos, vel, 1.0F, 0.9F, rf, lf, rh, lh);
		body.zRot += Mth.cos(pos * 0.45F) * 0.04F * vel;   // contoneo
		tail.zRot += Mth.sin(t * 0.2F) * 0.2F;
		if (s.agresivo) {   // crin erizada, orejas atrás, cola arriba
			mane.yScale = 1.5F; re.xRot += 0.5F; le.xRot += 0.5F; tail.xRot -= 0.8F;
		}
		float a = progreso(s.especial[0], t, 40);
		if (a >= 0) {   // risa: cabeza arriba a sacudidas y boca abierta
			float e = entrada(a);
			head.xRot -= (0.5F + Mth.sin(t * 2.2F) * 0.12F) * e;
			jaw.xRot += (0.5F + Mth.sin(t * 2.2F) * 0.3F) * e;
		}
		float g = progreso(s.ataque, t, 8);
		if (g >= 0) {
			float c = campana(g);
			head.xRot += 0.4F * c; jaw.xRot += 0.8F * c; rf.xRot -= 0.5F * c;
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
			case Hiena.OLFATEAR -> {
				head.xRot += (0.7F + 0.1F * Mth.sin(t * 1.5F)) * e;
				head.y += (2.5F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.06F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case Hiena.VIGILAR -> {
				head.xRot += (-0.2F) * e;
				head.yRot += (0.9F * Mth.sin(t * 0.1F)) * e;
				mane.yScale += (0.25F) * e;
				re.yRot += (0.4F * Mth.sin(t * 0.3F)) * e;
				le.yRot += (0.4F * Mth.sin(t * 0.26F + 1.7F)) * e;
				tail.xRot += (-0.3F) * e;
			}
			case Hiena.TUMBARSE -> {
				body.y += (7F) * e;
				head.y += (6.5F) * e;
				rf.y += (7.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (7.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (7.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (7.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.15F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				re.zRot += (0.15F * Mth.sin(t * 0.2F)) * e;
			}
			case Hiena.REVOLCARSE -> {
				body.y += (7F) * e;
				head.y += (6.5F) * e;
				rf.y += (7.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (7.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (7.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (7.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				rf.xRot += (0.5F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 0.45F + 2F)) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
				float ang = (1.1F + 0.8F * Mth.sin(t * 0.25F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			case Hiena.RISA -> {
				head.xRot += (-0.4F) * e;
				head.y += (-1F) * e;
				body.xRot += (-0.03F + 0.04F * Mth.sin(t * 2.6F)) * e;
				tail.xRot += (0.8F + 0.2F * Mth.sin(t * 2.6F)) * e;
			}
			case Hiena.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			default -> {}
		}
	}
}
