package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class CalamarGiganteModel extends AnimalModel {
	private final ModelPart body, fins, head, tR, tL;
	private final ModelPart[] arms = new ModelPart[8];

	public CalamarGiganteModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.fins = p("body", "fins"); this.head = p("head");
		this.tR = p("tentacle_r"); this.tL = p("tentacle_l");
		for (int i = 0; i < 8; i++) {
			this.arms[i] = p("arm" + i);
		}
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, impulso = s.valor[1];
		// las aletas ondulan siempre; el manto se contrae al impulsarse (propulsión a chorro)
		this.fins.zRot = Mth.sin(t * 0.25F) * 0.2F;
		float bomba = Mth.sin(t * (0.15F + impulso * 0.2F));
		this.body.xScale = this.body.yScale = 1.0F - Mth.abs(bomba) * 0.08F * (0.3F + impulso);
		// brazos: se abren y cierran como una flor al nadar, con ondulación propia
		for (int i = 0; i < 8; i++) {
			float a = i * Mth.PI / 4;
			float abre = (0.25F + bomba * 0.25F) * (1 - impulso * 0.6F);
			this.arms[i].xRot += -Mth.sin(a) * abre + Mth.sin(t * 0.2F + i) * 0.08F;
			this.arms[i].yRot += Mth.cos(a) * abre + Mth.cos(t * 0.2F + i) * 0.08F;
		}
		this.tR.yRot += Mth.sin(t * 0.13F) * 0.2F - 0.1F;
		this.tL.yRot += Mth.sin(t * 0.13F + 1.5F) * 0.2F + 0.1F;
		this.tR.xRot += Mth.sin(t * 0.11F) * 0.15F;
		this.tL.xRot += Mth.sin(t * 0.11F + 2F) * 0.15F;
		this.head.yRot += Mth.clamp(s.yRot, -20, 20) * Mth.DEG_TO_RAD;

		// ataque: los dos tentáculos largos salen disparados y vuelven
		float at = progreso(s.ataque, t, 12);
		if (at >= 0) {
			float c = campana(at);
			this.tR.zScale = this.tL.zScale = 1.0F + 0.5F * c;
			this.tR.yRot += 0.15F * c; this.tL.yRot -= 0.15F * c;
			for (ModelPart m : this.arms) {
				m.zScale = 1.0F + 0.2F * c;
			}
		}
	}
}
