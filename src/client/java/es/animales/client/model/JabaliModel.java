package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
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
	}
}
