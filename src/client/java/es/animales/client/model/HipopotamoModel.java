package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Hipopotamo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class HipopotamoModel extends AnimalModel {
	private final ModelPart body, tail, head, jaw, rEar, lEar, rf, lf, rh, lh;

	public HipopotamoModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.tail = p("body", "tail");
		this.head = p("head");
		this.jaw = p("head", "jaw");
		this.rEar = p("head", "right_ear");
		this.lEar = p("head", "left_ear");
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

		// trote corto y pesado; la barriga se bambolea
		andar(pos, vel, 0.7F, 0.7F, rf, lf, rh, lh);
		this.body.zRot += Mth.sin(pos * 0.7F) * 0.05F * vel;
		this.body.yScale = 1.0F + Mth.sin(t * 0.06F) * 0.012F;
		mirar(this.head, s, 15, 30);
		// las orejas giran como molinillos (para quitarse el agua)
		float molinillo = Mth.sin(t * 0.03F) > 0.9F ? Mth.sin(t * 2.5F) * 0.6F : 0;
		this.rEar.zRot -= molinillo;
		this.lEar.zRot += molinillo;
		this.tail.zRot = Mth.sin(t * 0.6F) * 0.4F;

		// bostezo amenazador: la boca se abre casi en ángulo recto
		float b = progreso(s.especial[Hipopotamo.ESP_BOSTEZO], t, 40);
		if (b >= 0) {
			float e = entrada(b);
			this.head.xRot -= 0.55F * e;
			this.jaw.xRot += 1.25F * e;
			this.head.y -= 0.5F * e;
		}
		// mordisco
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.jaw.xRot += 0.9F * c;
			this.head.xRot -= 0.3F * c;
			this.head.z -= 1.5F * c;
		}
	}
}
