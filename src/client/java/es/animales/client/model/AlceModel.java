package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Alce;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class AlceModel extends AnimalModel {
	private final ModelPart body, tail, head, rAnt, lAnt, rEar, lEar, rf, lf, rh, lh;

	public AlceModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.tail = p("body", "tail"); this.head = p("head");
		this.rAnt = p("head", "right_antler"); this.lAnt = p("head", "left_antler");
		this.rEar = p("head", "right_ear"); this.lEar = p("head", "left_ear");
		this.rf = p("right_front_leg"); this.lf = p("left_front_leg"); this.rh = p("right_hind_leg"); this.lh = p("left_hind_leg");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		cabezaCria(this.head, s, 1.35F);
		this.rAnt.visible = !s.isBaby;
		this.lAnt.visible = !s.isBaby;

		// zancadas altas y elásticas de patas largas
		andar(pos, vel, 0.7F, 0.5F, rf, lf, rh, lh);
		this.body.y -= Mth.abs(Mth.cos(pos * 0.5F)) * 0.8F * vel;
		this.head.y -= Mth.abs(Mth.cos(pos * 0.5F)) * 0.8F * vel;
		this.head.xRot += Mth.sin(pos * 0.5F) * 0.06F * vel;
		mirar(this.head, s, 15, 30);
		this.tail.zRot = Mth.sin(t * 0.2F) * 0.2F;
		float oreja = Mth.sin(t * 0.05F) > 0.95F ? Mth.sin(t * 2F) * 0.3F : 0;
		this.rEar.zRot -= oreja; this.lEar.zRot += oreja;

		// carga: cabeza baja con las astas por delante
		if (s.agresivo) {
			this.head.xRot += 0.4F;
			this.head.y += 2.0F;
		}
		float a = progreso(s.ataque, t, 12);
		if (a >= 0) {
			float c = campana(a);
			this.head.xRot -= 0.8F * c;
			this.head.yRot += Mth.sin(a * Mth.PI * 2) * 0.3F * c;
		}
		// bramido: cuello estirado hacia arriba
		float b = progreso(s.especial[Alce.ESP_BRAMAR], t, 50);
		if (b >= 0) {
			float e = entrada(b);
			this.head.xRot -= 0.9F * e;
			this.head.y -= 1.5F * e;
			this.head.z -= 1.0F * e;
		}
	}
}
