package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.LoboArtico;
import es.animales.entity.LoboArtico;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class LoboArticoModel extends AnimalModel {
	private final ModelPart body, tail, head, jaw, rEar, lEar, rf, lf, rh, lh;

	public LoboArticoModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.head = p("head"); this.jaw = p("head", "jaw");
		this.rEar = p("head", "right_ear"); this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.4F);
		andar(pos, vel, 1.1F, 0.75F, rf, lf, rh, lh);
		mirar(this.head, s, 25, 40);
		this.tail.zRot = Mth.sin(t * 0.12F) * 0.15F;
		this.tail.xRot += Mth.cos(pos * 0.75F) * 0.2F * vel;

		// agresivo: cabeza baja, orejas atrás, enseña los dientes, cola rígida
		if (s.agresivo) {
			this.head.xRot += 0.25F;
			this.head.y += 1.0F;
			this.rEar.xRot += 0.7F; this.lEar.xRot += 0.7F;
			this.jaw.xRot += 0.25F + Mth.sin(t * 0.5F) * 0.05F;
			this.tail.xRot -= 0.4F;
		}
		// aullido: hocico al cielo, boca en "o"
		float au = progreso(s.especial[LoboArtico.ESP_AULLAR], t, 60);
		if (au >= 0) {
			float e = entrada(au);
			this.head.xRot -= 1.1F * e;
			this.head.y -= 1.0F * e;
			this.jaw.xRot += 0.45F * e;
			this.body.xRot -= 0.15F * e;
			this.rh.xRot += 0.3F * e; this.lh.xRot += 0.3F * e;
			this.rEar.xRot += 0.4F * e; this.lEar.xRot += 0.4F * e;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) {
			float c = campana(a);
			this.head.z -= 2.0F * c;
			this.jaw.xRot += 0.7F * c;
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
			case LoboArtico.OLFATEAR_NIEVE -> {
				head.xRot += (0.8F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (3F) * e;
				head.z += (-1F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.08F) * e;
				tail.zRot += (0.25F * Mth.sin(t * 0.4F)) * e;
			}
			case LoboArtico.CAVAR -> {
				head.xRot += (0.7F) * e;
				head.y += (2F) * e;
				body.xRot += (0.1F) * e;
				rf.xRot += (-0.2F + 0.8F * Mth.sin(t * 0.9F)) * e;
				lf.xRot += (-0.2F + 0.8F * Mth.sin(t * 0.9F + 3.1F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case LoboArtico.TUMBARSE -> {
				body.y += (5F) * e;
				head.y += (4.5F) * e;
				rf.y += (5.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (5.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (5.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (5.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.35F) * e;
				head.zRot += (0.35F) * e;
				head.yRot += (0.1F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				tail.xRot += (1.2F) * e;
				tail.zRot += (0.5F) * e;
				rEar.zRot += (0.12F * Mth.sin(t * 0.2F)) * e;
			}
			case LoboArtico.REVOLCARSE -> {
				body.y += (5F) * e;
				head.y += (4.5F) * e;
				rf.y += (5.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (5.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (5.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (5.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				rf.xRot += (0.5F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 0.45F + 2F)) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
				float ang = (1.1F + 0.8F * Mth.sin(t * 0.25F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			case LoboArtico.AULLAR -> {
				head.xRot += (-0.95F) * e;
				head.y += (-1.5F) * e;
				body.xRot += (-0.08F) * e;
				tail.xRot += (0.5F + 0.1F * Mth.sin(t * 0.8F)) * e;
			}
			case LoboArtico.ESTIRARSE -> {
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
