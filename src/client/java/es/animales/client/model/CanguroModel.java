package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

public class CanguroModel extends AnimalModel {
	private final ModelPart body, head, rEar, lEar, rArm, lArm, tail, tailTip, rLeg, lLeg, rFoot, lFoot;

	public CanguroModel(final ModelPart root) {
		super(root);
		this.body = p("body");
		this.head = p("body", "head");
		this.rEar = p("body", "head", "right_ear");
		this.lEar = p("body", "head", "left_ear");
		this.rArm = p("body", "right_arm");
		this.lArm = p("body", "left_arm");
		this.tail = p("tail");
		this.tailTip = p("tail", "tail_tip");
		this.rLeg = p("right_leg");
		this.lLeg = p("left_leg");
		this.rFoot = p("right_leg", "right_leg_foot");
		this.lFoot = p("left_leg", "left_leg_foot");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks;
		float aire = s.valor[1];
		cabezaCria(this.head, s, 1.35F);
		mirar(this.head, s, 25, 40);

		// orejas giratorias, como antenas
		this.rEar.yRot += Mth.sin(t * 0.07F) * 0.4F;
		this.lEar.yRot += Mth.sin(t * 0.07F + 2F) * 0.4F;
		this.tail.xRot += Mth.sin(t * 0.05F) * 0.03F;
		this.rArm.xRot += Mth.sin(t * 0.08F) * 0.08F;
		this.lArm.xRot += Mth.sin(t * 0.08F + 0.5F) * 0.08F;

		// en el aire: cuerpo inclinado hacia delante, patas estiradas atrás, cola alta de contrapeso
		if (aire > 0) {
			this.body.xRot -= 0.55F * aire;
			this.head.xRot += 0.45F * aire;
			this.rLeg.xRot += 1.1F * aire; this.lLeg.xRot += 1.1F * aire;
			this.rFoot.xRot += 0.6F * aire; this.lFoot.xRot += 0.6F * aire;
			this.tail.xRot += 0.55F * aire;
			this.tailTip.xRot -= 0.3F * aire;
			this.rArm.xRot -= 0.6F * aire; this.lArm.xRot -= 0.6F * aire;
			this.rEar.xRot += 0.5F * aire; this.lEar.xRot += 0.5F * aire;
		} else {
			// al tocar el suelo se agacha un poco (amortigua)
			float pisada = s.walkAnimationSpeed;
			this.body.xRot -= 0.15F * pisada;
			this.rLeg.xRot -= 0.25F * pisada; this.lLeg.xRot -= 0.25F * pisada;
		}
	}
}
