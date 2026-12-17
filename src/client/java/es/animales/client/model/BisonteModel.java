package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Bisonte;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class BisonteModel extends AnimalModel {
	private final ModelPart body, tail, head, jaw, rf, lf, rh, lh;

	public BisonteModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.tail = p("body", "tail");
		this.head = p("head");
		this.jaw = p("head", "jaw");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);

		// paso pesado; la joroba sube y baja
		andar(pos, vel, 0.8F, 0.6F, rf, lf, rh, lh);
		this.body.y -= Mth.abs(Mth.cos(pos * 0.6F)) * 0.6F * vel;
		this.head.y -= Mth.abs(Mth.cos(pos * 0.6F)) * 0.6F * vel;
		mirar(this.head, s, 15, 30);
		this.tail.zRot = Mth.sin(t * 0.15F) * 0.25F;
		this.head.zRot += Mth.sin(t * 0.04F) > 0.95F ? Mth.sin(t * 1.5F) * 0.1F : 0;

		// carga: cabeza muy baja con los cuernos por delante
		if (s.agresivo) {
			this.head.xRot += 0.5F;
			this.head.y += 1.5F;
			this.head.z -= 1.0F;
			this.tail.xRot -= 0.8F;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.head.xRot -= 0.9F * c;
			this.head.z -= 2.0F * c;
			this.body.xRot -= 0.06F * c;
		}

		// pastando: morro al suelo, arrancando hierba
		float g = progreso(s.especial[Bisonte.ESP_PASTAR], t, 40);
		if (g >= 0) {
			float e = entrada(g);
			this.head.xRot += (0.8F + Mth.sin(t * 1.1F) * 0.1F) * e;
			this.head.y += 3.0F * e;
		}

		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias. Si se cambian, cambiar también tools/gen/poses.py (la vista previa). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		this.head.yRot *= 1 - e;
		switch (s.accion) {
			case Bisonte.REVOLCARSE -> {   // se revuelca en la tierra hasta quedar casi panza arriba
				float ang = (2.0F + Mth.sin(t * 0.22F) * 0.7F) * e;
				body.y += 6.5F * e;
				head.y += 6.5F * e; rf.y += 6.5F * e; lf.y += 6.5F * e; rh.y += 6.5F * e; lh.y += 6.5F * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang;
				rf.xRot += (-0.6F + Mth.sin(t * 0.5F) * 0.5F) * e; lf.xRot += (-0.6F + Mth.sin(t * 0.5F + 2.0F) * 0.5F) * e;
				rh.xRot += (0.6F + Mth.sin(t * 0.45F + 1.0F) * 0.5F) * e; lh.xRot += (0.6F + Mth.sin(t * 0.45F + 3.0F) * 0.5F) * e;
			}
			case Bisonte.NIEVE -> {   // aparta la nieve barriendo con la cabeza de lado a lado
				float v = Mth.sin(t * 0.2F);
				head.y += 4.5F * e;
				head.xRot += 0.75F * e;
				head.yRot += v * 0.8F * e;
				head.x += v * 2.0F * e;
			}
			case Bisonte.BRAMAR -> {   // estira la cabeza, abre la boca y se hincha
				head.xRot -= 0.3F * e;
				head.y += 1.5F * e;
				jaw.xRot += (0.55F + Mth.sin(t * 1.3F) * 0.08F) * e;
				body.yScale *= 1.0F + 0.05F * e;
				tail.xRot -= 0.9F * e;
			}
			case Bisonte.TOPETAZO -> {   // escarba con una pata, agacha la cabeza y empuja
				float ciclo = (t % 26) / 26.0F;
				float empuje = ciclo > 0.55F ? campana((ciclo - 0.55F) / 0.45F) : 0;
				head.y += 2.5F * e;
				head.xRot += 0.6F * e;
				head.z -= 3.5F * empuje * e;
				body.z -= 2.0F * empuje * e;
				rf.z -= 2.0F * empuje * e; lf.z -= 2.0F * empuje * e; rh.z -= 2.0F * empuje * e; lh.z -= 2.0F * empuje * e;
				if (ciclo < 0.55F) {
					rf.xRot += (-0.4F + Mth.sin(t * 0.9F) * 0.5F) * e;
				}
				tail.xRot -= 1.4F * e;
			}
			default -> {}
		}
	}
}
