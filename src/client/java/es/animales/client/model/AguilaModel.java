package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class AguilaModel extends AnimalModel {
	private final ModelPart body, head, tail, rWing, lWing, rTip, lTip, rLeg, lLeg;

	public AguilaModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.head = p("body", "head"); this.tail = p("body", "tail");
		this.rWing = p("body", "right_wing"); this.lWing = p("body", "left_wing");
		this.rTip = p("body", "right_wing", "right_wing_tip"); this.lTip = p("body", "left_wing", "left_wing_tip");
		this.rLeg = p("right_leg"); this.lLeg = p("left_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks;
		float vuelo = s.valor[1], picado = s.valor[2];
		cabezaCria(this.head, s, 1.3F);
		this.head.yRot += Mth.clamp(s.yRot, -60, 60) * Mth.DEG_TO_RAD;
		this.head.xRot += Mth.clamp(s.xRot, -30, 30) * Mth.DEG_TO_RAD;

		// posada: alas plegadas contra el cuerpo, cabeza vigilante con tirones rápidos
		float suelo = 1 - vuelo;
		this.rWing.zRot += 1.45F * suelo; this.lWing.zRot -= 1.45F * suelo;
		this.rWing.yRot -= 0.3F * suelo; this.lWing.yRot += 0.3F * suelo;
		this.rTip.zRot += 1.4F * suelo; this.lTip.zRot -= 1.4F * suelo;
		this.head.yRot += Mth.sin(t * 0.09F) > 0.85F ? 0.6F * suelo : 0;
		this.rLeg.xRot += Mth.cos(s.walkAnimationPos * 0.8F) * 0.6F * s.walkAnimationSpeed;
		this.lLeg.xRot -= Mth.cos(s.walkAnimationPos * 0.8F) * 0.6F * s.walkAnimationSpeed;

		// en vuelo: cuerpo horizontal, aleteos lentos y amplios alternados con planeo
		if (vuelo > 0) {
			float sube = Mth.clamp(s.velY * 6F, -1F, 1F);
			float ciclo = Mth.sin(t * 0.04F + s.semilla);
			float aletea = Mth.clamp(Math.max(sube, ciclo > 0.1F ? 1F : 0F), 0F, 1F);   // aletea al subir, planea al bajar
			float ph = t * 0.42F;
			float bajada = Mth.sin(ph);
			float ala = (bajada > 0 ? bajada : bajada * 0.6F) * aletea;   // bajada fuerte, subida lenta
			float punta = Mth.sin(ph - 0.7F) * aletea;                    // la punta va un poco por detrás
			this.body.xRot += (0.45F - sube * 0.3F) * vuelo;
			this.body.y -= (3.0F + bajada * 0.6F * aletea) * vuelo;
			this.head.xRot -= (0.45F - sube * 0.3F) * vuelo;
			this.rWing.zRot -= (ala * 0.75F + Mth.sin(t * 0.11F) * 0.04F) * vuelo;
			this.lWing.zRot += (ala * 0.75F + Mth.sin(t * 0.11F) * 0.04F) * vuelo;
			this.rWing.yRot -= Mth.cos(ph) * 0.15F * aletea * vuelo;
			this.lWing.yRot += Mth.cos(ph) * 0.15F * aletea * vuelo;
			this.rTip.zRot -= punta * 0.45F * vuelo;
			this.lTip.zRot += punta * 0.45F * vuelo;
			// en planeo, las puntas se curvan un poco hacia arriba
			this.rTip.zRot -= 0.15F * (1 - aletea) * vuelo;
			this.lTip.zRot += 0.15F * (1 - aletea) * vuelo;
			this.tail.xRot -= (0.15F + sube * 0.2F) * vuelo;
			this.tail.xScale = 1.0F + 0.4F * vuelo;
			this.tail.zRot = Mth.sin(t * 0.07F) * 0.12F * vuelo;
			// patas recogidas atrás
			this.rLeg.xRot += 1.2F * vuelo; this.lLeg.xRot += 1.2F * vuelo;
			this.rLeg.y -= 3.0F * vuelo; this.lLeg.y -= 3.0F * vuelo;
		}
		// en picado: alas pegadas hacia atrás, garras por delante
		if (picado > 0) {
			this.rWing.yRot -= 0.9F * picado; this.lWing.yRot += 0.9F * picado;
			this.rWing.zRot += 0.4F * picado; this.lWing.zRot -= 0.4F * picado;
			this.body.xRot += 0.3F * picado;
			this.rLeg.xRot -= 2.0F * picado; this.lLeg.xRot -= 2.0F * picado;
		}
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			this.head.xRot += 0.8F * c;
			this.rWing.zRot -= 0.6F * c; this.lWing.zRot += 0.6F * c;
		}
	}
}
