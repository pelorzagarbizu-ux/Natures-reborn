package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Cangrejo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cangrejo: anda de lado moviendo las ocho patas, mueve los ojos y abre y cierra las pinzas. */
public class CangrejoModel extends AnimalModel {
	private final ModelPart body, ojos, rc, lc, rp, lp, pincR, pincL, tipR, tipL, pr0, pr1, pr2, pr3, pl0, pl1, pl2, pl3;
	private final ModelPart[] patas = new ModelPart[8];

	public CangrejoModel(final ModelPart root) {
		super(root);
		body = p("body"); ojos = p("body", "eyes");
		rc = p("body", "right_claw"); lc = p("body", "left_claw");
		rp = p("body", "right_claw", "right_pincer", "right_pincer_tip"); lp = p("body", "left_claw", "left_pincer", "left_pincer_tip");
		for (int k = 0; k < 4; k++) {
			patas[k] = p("body", "right_leg_" + k);
			patas[k + 4] = p("body", "left_leg_" + k);
		}
		pincR = rc; pincL = lc; tipR = rp; tipL = lp;
		pr0 = patas[0]; pr1 = patas[1]; pr2 = patas[2]; pr3 = patas[3]; pl0 = patas[4]; pl1 = patas[5]; pl2 = patas[6]; pl3 = patas[7];
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, pos = s.walkAnimationPos, vel = s.walkAnimationSpeed;
		body.yRot += Mth.HALF_PI;   // va de lado
		for (int k = 0; k < 8; k++) {
			float f = Mth.sin(pos * 1.6F + k * 1.7F) * vel;
			patas[k].zRot += (k < 4 ? -1 : 1) * Math.max(0, f) * 0.5F;
			patas[k].yRot += Mth.cos(pos * 1.6F + k * 1.7F) * 0.3F * vel;
		}
		body.y -= Math.abs(Mth.sin(pos * 1.6F)) * 0.5F * vel;
		ojos.xRot += Mth.sin(t * 0.07F) * 0.15F;
		rp.xRot += Math.max(0, Mth.sin(t * 0.09F)) * 0.4F;
		lp.xRot += Math.max(0, Mth.sin(t * 0.08F + 2)) * 0.4F;
		float c = progreso(s.especial[0], t, 30);
		if (c >= 0) {   // levanta las pinzas amenazando
			float e = entrada(c);
			rc.xRot -= 0.8F * e; lc.xRot -= 0.8F * e; rp.xRot += Math.abs(Mth.sin(t * 1.2F)) * 0.6F * e; lp.xRot += Math.abs(Mth.sin(t * 1.2F + 1)) * 0.6F * e;
		}
		float a = progreso(s.ataque, t, 8);
		if (a >= 0) { rc.yRot -= 0.8F * campana(a); rp.xRot += 0.7F * campana(a); }
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		switch (s.accion) {
			case Cangrejo.ALZAR_PINZAS -> {
				pincR.xRot += (-0.8F) * e;
				pincL.xRot += (-0.8F) * e;
				tipR.xRot += (0.3F + 0.3F * Mth.sin(t * 1.2F)) * e;
				tipL.xRot += (0.3F + 0.3F * Mth.sin(t * 1.2F + 1F)) * e;
			}
			case Cangrejo.MIRAR_OJOS -> {
				ojos.xRot += (0.25F * Mth.sin(t * 0.35F)) * e;
				ojos.zRot += (0.2F * Mth.sin(t * 0.2F + 1F)) * e;
			}
			case Cangrejo.LIMPIAR_PINZA -> {
				pincR.yRot += (0.5F) * e;
				pincR.xRot += (-0.4F + 0.25F * Mth.sin(t * 1F)) * e;
				tipR.xRot += (0.3F * Mth.sin(t * 1F)) * e;
			}
			case Cangrejo.PATALEAR -> {
				pr0.zRot += (-0.1F + -0.3F * Mth.sin(t * 1.2F)) * e;
				pr1.zRot += (-0.1F + -0.3F * Mth.sin(t * 1.2F + 1.5F)) * e;
				pr2.zRot += (-0.1F + -0.3F * Mth.sin(t * 1.2F + 3F)) * e;
				pr3.zRot += (-0.1F + -0.3F * Mth.sin(t * 1.2F + 4.5F)) * e;
				pl0.zRot += (0.1F + 0.3F * Mth.sin(t * 1.2F + 0.8F)) * e;
				pl1.zRot += (0.1F + 0.3F * Mth.sin(t * 1.2F + 2.3F)) * e;
				pl2.zRot += (0.1F + 0.3F * Mth.sin(t * 1.2F + 3.8F)) * e;
				pl3.zRot += (0.1F + 0.3F * Mth.sin(t * 1.2F + 5.3F)) * e;
				body.zRot += (0.04F * Mth.sin(t * 1.2F)) * e;
			}
			case Cangrejo.ENCOGERSE -> {
				body.y += (1F) * e;
				pincR.xRot += (0.3F) * e;
				pincL.xRot += (0.3F) * e;
				ojos.xRot += (0.5F) * e;
				pr0.zRot += (-0.3F) * e;
				pl0.zRot += (0.3F) * e;
				pr3.zRot += (-0.3F) * e;
				pl3.zRot += (0.3F) * e;
			}
			case Cangrejo.SALUDAR -> {
				pincL.xRot += (-0.7F) * e;
				pincL.zRot += (0.4F * Mth.sin(t * 1.4F)) * e;
				tipL.xRot += (0.2F + 0.2F * Mth.sin(t * 1.4F)) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
