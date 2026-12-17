package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.OsoPolar;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Oso polar: paso pesado meciendo la cabeza, nado con las patas delanteras, de pie rugiendo y zarpazo. */
public class OsoPolarModel extends AnimalModel {
	private final ModelPart body, head, jaw, rf, lf, rh, lh;

	public OsoPolarModel(final ModelPart root) {
		super(root);
		body = p("body"); head = p("head"); jaw = p("head", "jaw");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed, pie = s.valor[1], nado = s.valor[2];
		cabezaCria(head, s, 1.4F);
		mirar(head, s, 20, 40);
		andar(pos, vel, 0.9F, 0.6F, rf, lf, rh, lh);
		head.yRot += Mth.sin(pos * 0.3F) * 0.12F * vel;
		body.zRot += Mth.cos(pos * 0.3F) * 0.03F * vel;
		if (nado > 0) {   // brazadas, patas traseras estiradas
			rf.xRot += (-0.6F + Mth.sin(t * 0.3F) * 0.9F) * nado; lf.xRot += (-0.6F + Mth.sin(t * 0.3F + Mth.PI) * 0.9F) * nado;
			rh.xRot += 1.0F * nado; lh.xRot += 1.0F * nado; head.xRot -= 0.3F * nado;
		}
		if (pie > 0) {
			body.xRot -= 1.0F * pie; body.y -= 2F * pie; head.y -= 11F * pie; head.z += 5F * pie; head.xRot -= 0.4F * pie;
			rf.y -= 11F * pie; lf.y -= 11F * pie; rf.z += 6F * pie; lf.z += 6F * pie; rf.xRot -= 1.2F * pie; lf.xRot -= 1.2F * pie;
			jaw.xRot += (0.5F + Mth.sin(t * 1.5F) * 0.1F) * pie;
		}
		// ataque: se pone de pie rugiendo y cae con un zarpazo de las dos patas
		float g = progreso(s.ataque, t, 18);
		if (g >= 0) {
			float al = g < 0.45F ? Mth.sin(g / 0.45F * Mth.HALF_PI) : Mth.cos((g - 0.45F) / 0.55F * Mth.HALF_PI);
			float zarpa = g > 0.45F ? Mth.sin((g - 0.45F) / 0.55F * Mth.PI) : 0F;
			body.xRot -= 1.0F * al; body.y -= 2F * al; head.y -= 11F * al; head.z += 5F * al; head.xRot -= 0.5F * al;
			rf.y -= 11F * al; lf.y -= 11F * al; rf.z += 6F * al; lf.z += 6F * al;
			rf.xRot -= 1.5F * al + 0.9F * zarpa; lf.xRot -= 1.5F * al + 0.9F * zarpa;
			rf.zRot += 0.35F * al; lf.zRot -= 0.35F * al;
			jaw.xRot += 0.7F * Math.max(al, zarpa);
			head.xRot += 0.5F * zarpa;
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.xRot *= 1 - e;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case OsoPolar.ACECHAR -> {   // tumbado, inmóvil, mirando el agujero; de pronto, zarpazo
				float f = (t % 100.0F) / 100.0F;
				float z = f > 0.82F ? Mth.sin((f - 0.82F) / 0.18F * Mth.PI) * e : 0;
				body.y += 8.0F * e - 2.0F * z;
				seguir(head, body);
				head.y += 3.0F * e - 3.0F * z;
				head.z -= 3.0F * z;
				head.xRot += 0.12F * e + 0.5F * z;
				jaw.xRot += 0.8F * z;
				rf.y += 7.5F * e - 3.0F * z; lf.y += 7.5F * e - 3.0F * z;
				rh.y += 7.5F * e; lh.y += 7.5F * e;
				rf.xRot -= 1.5F * e + 0.5F * z; lf.xRot -= 1.5F * e + 0.5F * z;
				rh.xRot += 1.5F * e; lh.xRot += 1.5F * e;
			}
			case OsoPolar.ROMPER_HIELO -> {   // se alza y cae con las dos manos sobre la nieve
				float u = (t % 30.0F) / 30.0F;
				float a = (u < 0.65F ? Mth.sin(u / 0.65F * Mth.HALF_PI) : Mth.clamp(1 - (u - 0.65F) / 0.15F, 0, 1)) * e;
				body.xRot -= 0.75F * a;
				body.y -= 1.0F * a;
				body.z += 2.0F * a;
				seguir(head, body); seguir(rf, body); seguir(lf, body);
				head.xRot += 0.55F * e - 0.3F * a;
				rf.xRot -= 0.6F * a; lf.xRot -= 0.6F * a;
			}
			case OsoPolar.REVOLCARSE -> {   // panza arriba, frotando el lomo en la nieve y pataleando
				float ang = e * (Mth.PI + Mth.sin(t * 0.25F) * 0.45F);
				body.y += 8.0F * e;
				head.y += 8.0F * e; rf.y += 8.0F * e; lf.y += 8.0F * e; rh.y += 8.0F * e; lh.y += 8.0F * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang;
				head.yRot += Mth.sin(t * 0.18F) * 0.4F * e;
				jaw.xRot += 0.3F * e;
				rf.xRot += (-0.5F + Mth.sin(t * 0.4F) * 0.6F) * e; lf.xRot += (-0.5F + Mth.sin(t * 0.4F + 2.0F) * 0.6F) * e;
				rh.xRot += (0.4F + Mth.sin(t * 0.35F + 1.0F) * 0.5F) * e; lh.xRot += (0.4F + Mth.sin(t * 0.35F + 3.0F) * 0.5F) * e;
			}
			case OsoPolar.OLFATEAR -> {   // de pie, con el hocico en alto, oliendo a lo lejos
				body.xRot -= 1.0F * e;
				body.y -= 2.0F * e;
				body.z += 3.0F * e;
				seguir(head, body); seguir(rf, body); seguir(lf, body);
				head.xRot += (-0.4F + Mth.sin(t * 1.6F) * 0.06F) * e;
				head.yRot += Mth.sin(t * 0.08F) * 0.6F * e;
				rf.xRot -= 0.35F * e; lf.xRot -= 0.35F * e;
			}
			default -> {}
		}
	}
}
