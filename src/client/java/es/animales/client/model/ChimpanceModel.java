package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Chimpance;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Chimpancé: lanza cosas con el brazo, pesca termitas con un palo y tamborilea el suelo. */
public class ChimpanceModel extends Primate4Model {
	private final ModelPart palo;

	public ChimpanceModel(final ModelPart root) {
		super(root);
		palo = p("left_arm", "stick");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float l = progreso(s.especial[1], t, 16);
		if (l >= 0) {   // lanza
			float e = l < 0.6F ? l / 0.6F : 1 - (l - 0.6F) / 0.4F * 1.5F;
			ra.xRot -= 3.0F * Mth.clamp(e, -0.5F, 1F); body.yRot += 0.3F * e;
		}
		float p = progreso(s.especial[2], t, 120);
		palo.visible = p >= 0;
		if (p >= 0) {   // pesca termitas: sentado, mete y saca el palo
			float e = entrada(p);
			body.y += 4F * e; body.xRot -= 0.3F * e; head.y += 4F * e; head.xRot += 0.4F * e;
			rl.xRot -= 1.4F * e; ll.xRot -= 1.4F * e; rl.y += 3F * e; ll.y += 3F * e; ra.y += 4F * e; la.y += 4F * e;
			la.xRot -= (0.9F + Mth.sin(t * 0.25F) * 0.35F) * e;
			ra.xRot -= (0.6F + Math.max(0, Mth.sin(t * 0.25F + 3)) * 1.2F) * e;   // se lleva el palo a la boca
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
			case Chimpance.DESPIOJARSE -> {
				la.xRot += (-1.4F + 0.12F * Mth.sin(t * 3F)) * e;
				ra.xRot += (-0.9F + 0.2F * Mth.sin(t * 3F + 1.5F)) * e;
				head.xRot += (0.4F) * e;
				head.zRot += (0.25F) * e;
				body.zRot += (0.08F) * e;
			}
			case Chimpance.TAMBORILEAR_PECHO -> {
				ra.xRot += (-1.2F + 0.5F * Mth.sin(t * 8F)) * e;
				la.xRot += (-1.2F + -0.5F * Mth.sin(t * 8F)) * e;
				body.xRot += (-0.25F) * e;
				head.xRot += (-0.25F) * e;
			}
			case Chimpance.MOVER_OREJAS -> {
				re.zRot += (0.3F * Mth.sin(t * 4F)) * e;
				le.zRot += (-0.3F * Mth.sin(t * 4F + 1.5F)) * e;
				head.yRot += (0.15F * Mth.sin(t * 0.7F)) * e;
			}
			case Chimpance.MASTICAR -> {
				head.xRot += (0.15F + 0.08F * Mth.sin(t * 7F)) * e;
				head.yRot += (0.1F * Mth.sin(t * 3F)) * e;
				la.xRot += (-1.1F) * e;
			}
			case Chimpance.BOSTEZAR -> {
				head.xRot += (-0.7F + 0.1F * Mth.sin(t * 1F)) * e;
				body.xRot += (-0.1F) * e;
				ra.xRot += (-0.4F) * e;
				la.xRot += (-0.4F) * e;
			}
			case Chimpance.BALANCEARSE -> {
				body.zRot += (0.1F * Mth.sin(t * 2F)) * e;
				head.zRot += (0.12F * Mth.sin(t * 2F + 1F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
			}
			default -> {}
		}
	}
}
