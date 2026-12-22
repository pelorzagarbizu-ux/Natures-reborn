package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Elefante;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Elefante: paso lento de columnas, orejas abanicando, trompa que se mueve sola, acciones propias y barrito. */
public class ElefanteModel extends AnimalModel {
	private final ModelPart body, tail, head, trunk, trunk2, trunk3, re, le, rf, lf, rh, lh;

	public ElefanteModel(final ModelPart root) {
		super(root);
		body = p("body"); tail = p("body", "tail"); head = p("head");
		trunk = p("head", "trunk"); trunk2 = p("head", "trunk", "trunk2"); trunk3 = p("head", "trunk", "trunk2", "trunk3");
		re = p("head", "right_ear"); le = p("head", "left_ear");
		rf = p("right_front_leg"); lf = p("left_front_leg"); rh = p("right_hind_leg"); lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(head, s, 1.3F);
		andar(pos, vel, 1.0F, 0.5F, rf, lf, rh, lh);
		mirar(head, s, 15, 25);
		// orejas abanicando y trompa curiosa
		re.yRot += Mth.sin(t * 0.12F) * 0.25F; le.yRot -= Mth.sin(t * 0.12F + 0.5F) * 0.25F;
		trunk.xRot += Mth.sin(t * 0.07F) * 0.12F; trunk.zRot += Mth.sin(pos * 0.48F - 0.8F) * 0.12F * vel; trunk2.zRot += Mth.sin(pos * 0.48F - 1.5F) * 0.14F * vel; trunk2.xRot += Mth.sin(t * 0.07F + 0.6F) * 0.15F;
		trunk3.xRot += Mth.sin(t * 0.07F + 1.2F) * 0.2F; trunk.zRot += Mth.sin(t * 0.05F) * 0.08F;
		tail.zRot += Mth.sin(t * 0.1F) * 0.2F;
		float b = progreso(s.especial[Elefante.ESP_BARRITO], t, 30);
		if (b >= 0) {
			float k = entrada(b);
			trunk.xRot -= 2.2F * k; trunk2.xRot -= 0.8F * k; trunk3.xRot -= 0.5F * k; head.xRot -= 0.35F * k;
			re.yRot -= 0.9F * k; le.yRot += 0.9F * k;   // orejas desplegadas
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {
			float c = campana(a);
			head.xRot += 0.5F * c; head.z -= 1.5F * c; rf.xRot -= 0.8F * c;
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
			case Elefante.DUCHA, Elefante.POLVO -> {   // la trompa baja a llenarse y se lanza por encima de la cabeza
				float u = (t % 50.0F) / 50.0F;
				float arriba = Mth.clamp((u - 0.45F) * 6.0F, 0, 1) * Mth.clamp((1 - u) * 6.0F, 0, 1);
				float abajo = 1 - arriba;
				trunk.xRot += (-0.45F * abajo - 2.3F * arriba) * e;
				trunk2.xRot += (-0.2F * abajo - 0.9F * arriba) * e;
				trunk3.xRot += (0.3F * abajo - 0.7F * arriba) * e;
				head.xRot += (0.3F * abajo - 0.3F * arriba) * e;
				head.y += 2.0F * abajo * e;
				re.yRot -= 0.5F * arriba * e; le.yRot += 0.5F * arriba * e;
				tail.zRot += Mth.sin(t * 0.4F) * 0.4F * e;
			}
			case Elefante.COMER -> {   // coge hierba con la trompa y se la lleva a la boca
				float u = (t % 60.0F) / 60.0F;
				float boca = Mth.clamp((u - 0.55F) * 6.0F, 0, 1) * Mth.clamp((1 - u) * 6.0F, 0, 1);
				float abajo = 1 - boca;
				float tiron = u > 0.42F && u < 0.55F ? Mth.sin(t * 1.8F) * 0.25F : 0;
				trunk.xRot += (-0.35F * abajo - 0.75F * boca) * e;
				trunk2.xRot += (-0.1F * abajo + 1.5F * boca + tiron) * e;
				trunk3.xRot += (-0.5F * abajo + 1.5F * boca) * e;
				trunk.zRot += tiron * e;
				head.xRot += 0.2F * abajo * e;
				head.y += 3.0F * abajo * e;
				jaw(boca * e, t);
			}
			case Elefante.ABANICAR -> {   // abanica las orejas para refrescarse y balancea la trompa
				float f = 0.5F + Mth.sin(t * 0.35F) * 0.5F;
				re.yRot -= 1.1F * f * e; le.yRot += 1.1F * f * e;
				head.zRot += Mth.sin(t * 0.09F) * 0.07F * e;
				trunk.zRot += Mth.sin(t * 0.09F) * 0.35F * e;
				trunk2.zRot += Mth.sin(t * 0.09F - 0.8F) * 0.35F * e;
				trunk3.xRot -= 0.5F * e;
				tail.zRot += Mth.sin(t * 0.3F) * 0.6F * e;
				rh.xRot -= 0.22F * e;
				rh.y -= 1.0F * e;
			}
			default -> {}
		}
		this.rodillas(e);
	}

	/** Mastica: la cabeza sube y baja un poco mientras tiene la comida en la boca. */
	private void jaw(final float fuerza, final float t) {
		head.xRot += Mth.sin(t * 0.9F) * 0.05F * fuerza;
	}
}
