package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Rinoceronte;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Rinoceronte: paso pesado, orejas giratorias, cabeza baja si está enfadado, escarba antes de cargar. */
public class RinoceronteModel extends AnimalModel {
	private final ModelPart body, tail, head, re, le, rf, lf, rh, lh;

	public RinoceronteModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head");
		re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.35F);
		andar(pos, vel, 0.8F, 0.7F, rf, lf, rh, lh);
		body.y += Mth.abs(Mth.sin(pos * 0.7F)) * 0.6F * vel;
		mirar(head, s, 12, 25);
		re.yRot += Mth.sin(t * 0.15F) * 0.3F; le.yRot -= Mth.sin(t * 0.13F) * 0.3F;
		tail.zRot += Mth.sin(t * 0.2F) * 0.3F;
		float baja = s.valor[1];
		head.xRot += 0.35F * baja; head.y += 1.0F * baja; re.xRot -= 0.5F * baja; le.xRot -= 0.5F * baja;
		float e = progreso(s.especial[Rinoceronte.ESP_ESCARBAR], t, 20);
		if (e >= 0) {
			rf.xRot += Mth.sin(t * 1.4F) * 0.7F; head.xRot += 0.3F; tail.xRot -= 0.8F;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			head.xRot -= 0.7F * c; head.z -= 2F * c;
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.xRot *= 1 - e * 0.6F;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Rinoceronte.PASTAR -> {   // morro pegado a la hierba, masticando y avanzando la cabeza
				head.y += 3.0F * e;
				head.xRot += (0.45F + Mth.sin(t * 0.6F) * 0.05F) * e;
				head.yRot += Mth.sin(t * 0.08F) * 0.35F * e;
				tail.zRot += Mth.sin(t * 0.3F) * 0.5F * e;
			}
			case Rinoceronte.BARRO -> {   // se tumba de lado en el barro y se reboza
				float ang = e * (1.4F + Mth.sin(t * 0.22F) * 0.3F);
				body.y += 7.0F * e;
				head.y += 7.0F * e; rf.y += 7.0F * e; lf.y += 7.0F * e; rh.y += 7.0F * e; lh.y += 7.0F * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang;
				rf.xRot += Mth.sin(t * 0.45F) * 0.5F * e; lf.xRot += Mth.sin(t * 0.45F + 2.0F) * 0.5F * e;
				rh.xRot += Mth.sin(t * 0.4F + 1.0F) * 0.4F * e; lh.xRot += Mth.sin(t * 0.4F + 3.0F) * 0.4F * e;
			}
			case Rinoceronte.FROTAR -> {   // restriega el cuerno contra el suelo, de lado a lado
				float v = Mth.sin(t * 0.45F);
				head.y += 2.5F * e;
				head.xRot += 0.4F * e;
				head.yRot += v * 0.5F * e;
				head.zRot += v * 0.3F * e;
				body.zRot += v * 0.04F * e;
			}
			case Rinoceronte.SIESTA -> {   // tumbado sobre la panza, con las patas recogidas, respirando despacio
				body.y += 7.0F * e;
				body.yScale *= 1.0F + Mth.sin(t * 0.07F) * 0.035F * e;
				head.y += 7.0F * e;
				head.xRot -= 0.12F * e;
				rf.y += 6.0F * e; lf.y += 6.0F * e; rh.y += 6.0F * e; lh.y += 6.0F * e;
				rf.xRot -= 1.57F * e; lf.xRot -= 1.57F * e;
				rh.xRot += 1.57F * e; lh.xRot += 1.57F * e;
				re.zRot += Mth.sin(t * 0.5F) * (t % 80.0F < 10.0F ? 0.4F : 0) * e;
			}
			default -> {}
		}
	}
}
