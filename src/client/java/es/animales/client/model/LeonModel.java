package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Leon;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** León: paso pesado con balanceo de hombros, acecho agachado, rugido con la boca abierta, siesta tumbado. */
public class LeonModel extends AnimalModel {
	private final ModelPart body, mane, maneBody, tail, tip, head, jaw, rf, lf, rh, lh;

	public LeonModel(final ModelPart root) {
		super(root);
		body = p("body"); maneBody = p("body", "mane_body"); tail = p("body", "tail"); tip = p("body", "tail", "tail_tip");
		head = p("head"); jaw = p("head", "jaw"); mane = p("head", "mane");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		mane.visible = s.macho && !s.isBaby;
		maneBody.visible = s.macho && !s.isBaby;
		cabezaCria(head, s, 1.35F);
		if (!s.macho && !s.isBaby) {   // leona: más esbelta, cabeza más fina y patas más largas
			body.xScale = 0.86F; body.yScale = 0.92F;
			head.xScale = 0.9F; head.yScale = 0.92F; head.zScale = 1.05F;
			head.y += 0.5F;
			rf.xScale = lf.xScale = rh.xScale = lh.xScale = 0.88F;
			rf.zScale = lf.zScale = rh.zScale = lh.zScale = 0.88F;
		}
		andar(pos, vel, 1.0F, 0.75F, rf, lf, rh, lh);
		body.zRot += Mth.sin(pos * 0.75F) * 0.04F * vel;
		head.y += Mth.sin(pos * 1.5F) * 0.4F * vel;
		mirar(head, s, 25, 45);
		tail.yRot += Mth.sin(t * 0.08F) * 0.35F; tail.xRot += Mth.sin(t * 0.06F) * 0.1F;
		tip.xRot += Mth.sin(t * 0.08F + 1) * 0.3F;
		float ag = s.valor[0];
		if (ag > 0) {   // acecho: pecho al suelo, cabeza baja y estirada
			body.y += 2.5F * ag; head.y += 3.0F * ag; head.z -= 1.0F * ag;
			rf.xRot -= 0.3F * ag; lf.xRot -= 0.3F * ag; rh.xRot += 0.4F * ag; lh.xRot += 0.4F * ag;
			rf.y += 1.5F * ag; lf.y += 1.5F * ag; tail.xRot += 0.6F * ag;
		}
		float r = progreso(s.especial[es.animales.entity.Leon.ESP_RUGIDO], t, 40);
		if (r >= 0) {
			float k = entrada(r);
			head.xRot -= 0.45F * k; jaw.xRot += 0.9F * k; head.zRot += Mth.sin(t * 1.5F) * 0.05F * k;
		}
		float ty = progreso(s.especial[es.animales.entity.Leon.ESP_TUMBARSE], t, 400);
		if (ty >= 0) {   // tumbado al sol, patas delanteras estiradas, cola dando golpes
			float k = Mth.clamp(Math.min(ty, 1 - ty) * 20F, 0F, 1F);
			body.y += 5.5F * k; head.y += 5.0F * k;
			rf.xRot -= 1.5F * k; lf.xRot -= 1.5F * k; rf.y += 5F * k; lf.y += 5F * k; rf.z -= 2F * k; lf.z -= 2F * k;
			rh.xRot += 1.4F * k; lh.xRot += 1.4F * k; rh.y += 5F * k; lh.y += 5F * k;
			jaw.xRot += Math.max(0, Mth.sin(t * 0.05F)) * 0.6F * k;   // bostezos
			tail.xRot += 0.9F * k;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			rf.xRot -= 1.6F * c; rf.y -= 2F * c; jaw.xRot += 0.7F * c; head.xRot += 0.2F * c;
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
			case Leon.BOSTEZAR -> {
				head.xRot += (-0.6F) * e;
				jaw.xRot += (1.05F + 0.1F * Mth.sin(t * 1.2F)) * e;
				body.xRot += (-0.05F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			case Leon.LAMERSE -> {
				rf.xRot += (-1.35F + 0.1F * Mth.sin(t * 2F)) * e;
				rf.y += (-1.5F) * e;
				head.xRot += (0.6F + 0.12F * Mth.sin(t * 2F)) * e;
				head.yRot += (-0.5F) * e;
				jaw.xRot += (0.1F + 0.15F * Mth.sin(t * 1.8F)) * e;
				body.zRot += (0.05F) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
			}
			case Leon.ESTIRARSE -> {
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
			case Leon.REVOLCARSE -> {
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
			case Leon.OTEAR -> {
				head.xRot += (-0.28F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.4F)) * e;
				body.xRot += (-0.04F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
			}
			case Leon.SACUDIR_CABEZA -> {
				head.yRot += (0.45F * Mth.sin(t * 2.4F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 1.7F)) * e;
				tail.zRot += (0.7F * Mth.sin(t * 1.6F)) * e;
			}
			default -> {}
		}
	}
}
