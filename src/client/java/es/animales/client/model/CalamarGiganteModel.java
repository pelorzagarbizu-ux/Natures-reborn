package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.CalamarGigante;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class CalamarGiganteModel extends AnimalModel {
	private final ModelPart body, fins, head, tenR, tenL, clubR, clubL;
	private final ModelPart a0, a1, a2, a3, a4, a5, a6, a7, t0, t1, t2, t3, t4, t5, t6, t7;
	private final ModelPart[] arms = new ModelPart[8];
	private final ModelPart[] tips = new ModelPart[8];

	public CalamarGiganteModel(final ModelPart root) {
		super(root);
		this.body = p("body"); this.fins = p("body", "fins"); this.head = p("head");
		this.tenR = p("tentacle_r"); this.tenL = p("tentacle_l");
		this.clubR = p("tentacle_r", "club_r"); this.clubL = p("tentacle_l", "club_l");
		for (int i = 0; i < 8; i++) {
			this.arms[i] = p("arm" + i);
			this.tips[i] = p("arm" + i, "arm" + i + "_tip");
		}
		a0 = arms[0]; a1 = arms[1]; a2 = arms[2]; a3 = arms[3]; a4 = arms[4]; a5 = arms[5]; a6 = arms[6]; a7 = arms[7];
		t0 = tips[0]; t1 = tips[1]; t2 = tips[2]; t3 = tips[3]; t4 = tips[4]; t5 = tips[5]; t6 = tips[6]; t7 = tips[7];
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, impulso = s.valor[1];
		// las aletas ondulan siempre; el manto se contrae al impulsarse (propulsión a chorro)
		this.fins.zRot = Mth.sin(t * 0.25F) * 0.2F;
		float bomba = Mth.sin(t * (0.15F + impulso * 0.2F));
		this.body.xScale = this.body.yScale = 1.0F - Mth.abs(bomba) * 0.08F * (0.3F + impulso);
		// brazos: se abren y cierran como una flor al nadar, con ondulación propia; las puntas siguen con retraso
		for (int i = 0; i < 8; i++) {
			float a = i * Mth.PI / 4;
			float abre = (0.25F + bomba * 0.25F) * (1 - impulso * 0.6F);
			this.arms[i].xRot += -Mth.sin(a) * abre + Mth.sin(t * 0.2F + i) * 0.08F;
			this.arms[i].yRot += Mth.cos(a) * abre + Mth.cos(t * 0.2F + i) * 0.08F;
			this.tips[i].xRot += Mth.sin(t * 0.2F + i - 0.8F) * 0.14F;
			this.tips[i].yRot += Mth.cos(t * 0.2F + i - 0.8F) * 0.14F;
		}
		this.tenR.yRot += Mth.sin(t * 0.13F) * 0.2F - 0.1F;
		this.tenL.yRot += Mth.sin(t * 0.13F + 1.5F) * 0.2F + 0.1F;
		this.tenR.xRot += Mth.sin(t * 0.11F) * 0.15F;
		this.tenL.xRot += Mth.sin(t * 0.11F + 2F) * 0.15F;
		this.clubR.xRot += Mth.sin(t * 0.13F - 0.9F) * 0.12F;
		this.clubL.xRot += Mth.sin(t * 0.13F + 0.6F) * 0.12F;
		this.head.yRot += Mth.clamp(s.yRot, -20, 20) * Mth.DEG_TO_RAD;

		// ataque: los dos tentáculos largos salen disparados y vuelven
		float at = progreso(s.ataque, t, 12);
		if (at >= 0) {
			float c = campana(at);
			this.tenR.zScale = this.tenL.zScale = 1.0F + 0.5F * c;
			this.tenR.yRot += 0.15F * c; this.tenL.yRot -= 0.15F * c;
			for (ModelPart m : this.arms) {
				m.zScale = 1.0F + 0.2F * c;
			}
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
			case CalamarGigante.ONDULAR_ALETAS -> {
				fins.zRot += (0.5F * Mth.sin(t * 1.4F)) * e;
				body.y += (0.5F * Mth.sin(t * 0.7F)) * e;
				t0.xRot += (0.25F * Mth.sin(t * 0.7F)) * e;
				t1.xRot += (0.25F * Mth.sin(t * 0.7F + 0.5F)) * e;
				t2.xRot += (0.25F * Mth.sin(t * 0.7F + 1F)) * e;
				t3.xRot += (0.25F * Mth.sin(t * 0.7F + 1.5F)) * e;
				t4.xRot += (0.25F * Mth.sin(t * 0.7F + 2F)) * e;
				t5.xRot += (0.25F * Mth.sin(t * 0.7F + 2.5F)) * e;
				t6.xRot += (0.25F * Mth.sin(t * 0.7F + 3F)) * e;
				t7.xRot += (0.25F * Mth.sin(t * 0.7F + 3.5F)) * e;
			}
			case CalamarGigante.ABRIR_BRAZOS -> {
				a0.xRot += (0.05F * Mth.sin(t * 1F)) * e;
				a0.yRot += (0.6F + 0.05F * Mth.sin(t * 1F)) * e;
				a1.xRot += (-0.424F + 0.05F * Mth.sin(t * 1F + 1F)) * e;
				a1.yRot += (0.424F + 0.05F * Mth.sin(t * 1F + 1F)) * e;
				a2.xRot += (-0.6F + 0.05F * Mth.sin(t * 1F + 2F)) * e;
				a2.yRot += (0F + 0.05F * Mth.sin(t * 1F + 2F)) * e;
				a3.xRot += (-0.424F + 0.05F * Mth.sin(t * 1F + 3F)) * e;
				a3.yRot += (-0.424F + 0.05F * Mth.sin(t * 1F + 3F)) * e;
				a4.xRot += (-0F + 0.05F * Mth.sin(t * 1F + 4F)) * e;
				a4.yRot += (-0.6F + 0.05F * Mth.sin(t * 1F + 4F)) * e;
				a5.xRot += (0.424F + 0.05F * Mth.sin(t * 1F + 5F)) * e;
				a5.yRot += (-0.424F + 0.05F * Mth.sin(t * 1F + 5F)) * e;
				a6.xRot += (0.6F + 0.05F * Mth.sin(t * 1F + 6F)) * e;
				a6.yRot += (-0F + 0.05F * Mth.sin(t * 1F + 6F)) * e;
				a7.xRot += (0.424F + 0.05F * Mth.sin(t * 1F + 7F)) * e;
				a7.yRot += (0.424F + 0.05F * Mth.sin(t * 1F + 7F)) * e;
				tenR.yRot += (0.5F) * e;
				tenL.yRot += (-0.5F) * e;
			}
			case CalamarGigante.CHORRO -> {
				a0.xRot += (0F) * e;
				a0.yRot += (-0.2F) * e;
				a1.xRot += (0.141F) * e;
				a1.yRot += (-0.141F) * e;
				a2.xRot += (0.2F) * e;
				a2.yRot += (-0F) * e;
				a3.xRot += (0.141F) * e;
				a3.yRot += (0.141F) * e;
				a4.xRot += (0F) * e;
				a4.yRot += (0.2F) * e;
				a5.xRot += (-0.141F) * e;
				a5.yRot += (0.141F) * e;
				a6.xRot += (-0.2F) * e;
				a6.yRot += (0F) * e;
				a7.xRot += (-0.141F) * e;
				a7.yRot += (-0.141F) * e;
				tenR.yRot += (-0.25F) * e;
				tenL.yRot += (0.25F) * e;
				fins.zRot += (0.3F * Mth.sin(t * 2.5F)) * e;
			}
			case CalamarGigante.BARRER_TENTACULOS -> {
				tenR.yRot += (0.7F * Mth.sin(t * 1.3F)) * e;
				tenL.yRot += (0.7F * Mth.sin(t * 1.3F + 3.14F)) * e;
				clubR.xRot += (0.4F * Mth.sin(t * 1.3F + 1F)) * e;
				clubL.xRot += (0.4F * Mth.sin(t * 1.3F + 4.1F)) * e;
			}
			case CalamarGigante.MIRAR -> {
				head.yRot += (0.5F * Mth.sin(t * 0.8F)) * e;
				head.xRot += (0.15F) * e;
				body.yRot += (0.1F * Mth.sin(t * 0.8F)) * e;
			}
			default -> {}
		}
	}
}
