package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.OsoPardo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class OsoPardoModel extends AnimalModel {
	private final ModelPart body, head, jaw, rf, lf, rh, lh;

	public OsoPardoModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.head = p("head"); this.jaw = p("head", "jaw");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);

		// andar pesado de plantígrado: hombros que ruedan y cabeza que se balancea
		andar(pos, vel, 0.9F, 0.6F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 0.6F) * 0.06F * vel;
		this.head.yRot += Mth.sin(pos * 0.6F) * 0.12F * vel;
		mirar(this.head, s, 20, 35);
		this.body.yScale = 1.0F + Mth.sin(t * 0.06F) * 0.012F;
		// olfatea el aire de vez en cuando
		if (s.accion == 0 && Mth.sin(t * 0.04F) > 0.9F) {
			this.head.xRot -= 0.3F;
			this.head.y += Mth.sin(t * 2F) * 0.2F;
		}

		// alzarse sobre las patas traseras rugiendo
		float al = progreso(s.especial[OsoPardo.ESP_ALZARSE], t, 40);
		if (al >= 0) {
			float e = entrada(al);
			this.body.xRot -= 1.1F * e;
			this.body.y -= 2.0F * e; this.body.z += 3.0F * e;
			this.head.y -= 11.0F * e; this.head.z += 5.5F * e;
			this.head.xRot -= 0.4F * e;
			this.jaw.xRot += (0.6F + Mth.sin(t * 2.2F) * 0.1F) * e;
			this.rf.y -= 10.0F * e; this.lf.y -= 10.0F * e;
			this.rf.z += 5.0F * e; this.lf.z += 5.0F * e;
			this.rf.xRot -= 1.2F * e + Mth.sin(t * 0.8F) * 0.2F * e;
			this.lf.xRot -= 1.2F * e - Mth.sin(t * 0.8F) * 0.2F * e;
			this.rf.zRot += 0.3F * e; this.lf.zRot -= 0.3F * e;
		}
		// ataque: se pone de pie rugiendo y cae con un zarpazo de las dos patas
		float a = progreso(s.ataque, t, 18);
		if (a >= 0) {
			float e = a < 0.45F ? Mth.sin(a / 0.45F * Mth.HALF_PI) : Mth.cos((a - 0.45F) / 0.55F * Mth.HALF_PI);
			float zarpa = a > 0.45F ? Mth.sin((a - 0.45F) / 0.55F * Mth.PI) : 0F;
			this.body.xRot -= 1.1F * e;
			this.body.y -= 2.0F * e; this.body.z += 3.0F * e;
			this.head.y -= 11.0F * e; this.head.z += 5.5F * e;
			this.head.xRot -= 0.45F * e - 0.5F * zarpa;
			this.rf.y -= 10.0F * e; this.lf.y -= 10.0F * e;
			this.rf.z += 5.0F * e; this.lf.z += 5.0F * e;
			this.rf.xRot -= 1.5F * e + 0.9F * zarpa; this.lf.xRot -= 1.5F * e + 0.9F * zarpa;
			this.rf.zRot += 0.35F * e; this.lf.zRot -= 0.35F * e;
			this.jaw.xRot += 0.7F * Math.max(e, zarpa);
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias del oso. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		this.head.xRot *= 1 - e;
		this.head.yRot *= 1 - e;
		switch (s.accion) {
			case OsoPardo.RASCARSE -> {   // de pie, frotando la espalda arriba y abajo contra el tronco
				float r = Mth.sin(t * 0.55F) * e;
				body.xRot -= 1.45F * e;
				body.y += -1.5F * e + r * 1.3F;
				body.z += 6.0F * e;
				body.zRot += Mth.cos(t * 0.55F) * 0.1F * e;
				seguir(head, body); seguir(rf, body); seguir(lf, body);
				head.xRot += -0.25F * e + r * 0.12F;
				head.zRot += Mth.sin(t * 0.27F) * 0.22F * e;
				jaw.xRot += 0.25F * e;
				rf.xRot -= 0.5F * e; lf.xRot -= 0.5F * e;
				rf.zRot += 0.35F * e; lf.zRot -= 0.35F * e;
			}
			case OsoPardo.ESCARBAR -> {   // hocico en la tierra y las zarpas cavando por turnos
				float g = Mth.sin(t * 0.7F);
				body.xRot += 0.22F * e;
				body.y += 1.5F * e;
				seguir(head, body);
				head.y += 2.5F * e;
				head.xRot += (0.75F + Mth.sin(t * 0.35F) * 0.08F) * e;
				head.yRot += Mth.sin(t * 0.2F) * 0.25F * e;
				rf.xRot -= (0.3F + Math.max(0, g) * 0.9F) * e; lf.xRot -= (0.3F + Math.max(0, -g) * 0.9F) * e;
				rf.y -= Math.max(0, g) * 1.5F * e; lf.y -= Math.max(0, -g) * 1.5F * e;
			}
			case OsoPardo.PESCAR -> {   // acecha el agua y suelta un zarpazo de lado
				float f = (t % 40.0F) / 40.0F;
				float z = f > 0.6F ? Mth.sin((f - 0.6F) / 0.4F * Mth.PI) * e : 0;
				body.xRot += 0.14F * e;
				body.y += 1.0F * e;
				body.zRot -= 0.12F * z;
				seguir(head, body);
				head.y += 2.0F * e;
				head.xRot += 0.65F * e;
				head.yRot += 0.45F * z;
				jaw.xRot += 0.5F * z;
				rf.xRot -= 1.5F * z; rf.zRot += 0.8F * z; rf.y -= 2.0F * z;
			}
			case OsoPardo.SENTARSE -> {   // sentado de culo, se rasca la barriga y bosteza
				body.xRot -= 0.95F * e;
				body.y += 4.5F * e;
				body.z += 2.0F * e;
				seguir(head, body); seguir(rf, body); seguir(lf, body);
				head.xRot += 0.1F * e;
				head.yRot += Mth.sin(t * 0.05F) * 0.4F * e;
				rf.xRot -= 0.25F * e; lf.xRot -= 0.25F * e;
				if (Mth.sin(t * 0.06F) > 0) {
					rf.xRot -= (0.35F + Mth.sin(t * 1.2F) * 0.2F) * e;
					rf.zRot -= 0.35F * e;
				}
				if (t % 100.0F < 30.0F) {
					float b = Mth.sin(t % 100.0F / 30.0F * Mth.PI) * e;
					jaw.xRot += 0.8F * b;
					head.xRot -= 0.35F * b;
				}
				rh.y += 7.0F * e; lh.y += 7.0F * e;
				rh.z -= 3.0F * e; lh.z -= 3.0F * e;
				rh.xRot -= 1.5F * e; lh.xRot -= 1.5F * e;
				rh.yRot += 0.25F * e; lh.yRot -= 0.25F * e;
			}
			default -> {}
		}
	}
}
