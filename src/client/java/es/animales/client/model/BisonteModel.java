package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Bisonte;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class BisonteModel extends AnimalModel {
	private final ModelPart body, tail, head, rf, lf, rh, lh;

	public BisonteModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.tail = p("body", "tail");
		this.head = p("head");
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
	}
}
