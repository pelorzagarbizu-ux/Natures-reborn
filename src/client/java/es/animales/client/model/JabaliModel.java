package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Jabali;
import es.animales.entity.Jabali;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class JabaliModel extends AnimalModel {
	private final ModelPart body, mane, tail, head, rEar, lEar, jaw, rf, lf, rh, lh;

	public JabaliModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.mane = p("body", "mane");
		this.tail = p("body", "tail");
		this.head = p("head");
		this.rEar = p("head", "right_ear");
		this.lEar = p("head", "left_ear");
		this.jaw = p("head", "jaw");
		this.rf = p("right_front_leg");
		this.lf = p("left_front_leg");
		this.rh = p("right_hind_leg");
		this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks;
		float pos = s.walkAnimationPos;
		float vel = s.walkAnimationSpeed;

		// trote corto y nervioso
		andar(pos, vel, 1.15F, 0.95F, rf, lf, rh, lh);
		this.body.y += Mth.abs(Mth.cos(pos * 0.95F)) * -0.6F * vel;
		this.head.y += Mth.abs(Mth.cos(pos * 0.95F)) * -0.5F * vel;
		cabezaCria(this.head, s, 1.4F);
		mirar(this.head, s, 25, 35);

		// cola que no para quieta, orejas que se sacuden de vez en cuando
		this.tail.zRot = Mth.sin(t * 0.35F) * 0.3F;
		this.tail.xRot += Mth.cos(pos * 0.95F) * 0.4F * vel;
		float sacudida = Mth.sin(t * 0.07F) > 0.96F ? Mth.sin(t * 2.2F) * 0.35F : 0;
		this.rEar.zRot -= sacudida;
		this.lEar.zRot += sacudida;
		// respira
		this.body.yScale = 1.0F + Mth.sin(t * 0.08F) * 0.012F;

		// embestida: cabeza baja, crin erizada, orejas atrás
		if (s.agresivo) {
			this.head.xRot += 0.45F;
			this.head.y += 1.0F;
			this.mane.yScale = 1.45F;
			this.mane.y -= 0.6F;
			this.rEar.xRot += 0.6F;
			this.lEar.xRot += 0.6F;
			this.body.xRot += 0.06F;
		}

		// cornada con los colmillos hacia arriba
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.head.xRot -= c * 0.95F;
			this.head.z -= c * 1.5F;
			this.jaw.xRot += c * 0.5F;
		}

		// hozar: hocico al suelo removiendo la tierra
		float h = progreso(s.especial[Jabali.ESP_HOZAR], t, 50);
		if (h >= 0) {
			float entra = entrada(h);
			this.head.xRot += entra * (0.95F + Mth.sin(t * 1.3F) * 0.18F);
			this.head.y += entra * 2.2F;
			this.head.yRot += entra * Mth.sin(t * 0.6F) * 0.25F;
			this.jaw.xRot += entra * Mth.abs(Mth.sin(t * 1.3F)) * 0.3F;
			this.body.xRot += entra * 0.08F;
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
			case Jabali.REVOLCARSE -> {
				body.y += (3.5F) * e;
				head.y += (3F) * e;
				rf.y += (4F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (4F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (4F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (4F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				rf.xRot += (0.5F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 0.45F + 2F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 0.4F)) * e;
				float ang = (1.15F + 0.5F * Mth.sin(t * 0.25F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			case Jabali.TUMBARSE -> {
				body.y += (3.5F) * e;
				head.y += (3F) * e;
				rf.y += (4F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (4F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (4F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (4F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.35F) * e;
				head.yRot += (0.2F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			case Jabali.ROZARSE -> {
				body.zRot += (0.12F * Mth.sin(t * 0.7F)) * e;
				body.x += (0.9F * Mth.sin(t * 0.7F)) * e;
				head.zRot += (0.25F) * e;
				head.yRot += (0.5F) * e;
				rf.zRot += (0.2F * Mth.sin(t * 0.7F)) * e;
				lf.zRot += (0.2F * Mth.sin(t * 0.7F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 0.7F)) * e;
			}
			case Jabali.OLFATEAR -> {
				head.xRot += (-0.55F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (-1F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (-0.05F) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.5F)) * e;
			}
			case Jabali.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Jabali.ESTIRAR_PATA -> {
				lh.xRot += (0.9F + 0.08F * Mth.sin(t * 0.7F)) * e;
				lh.y += (-0.5F) * e;
				body.xRot += (-0.03F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
