package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Tiburon;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tiburón: nada con un vaivén de cola que recorre todo el cuerpo y abre la mandíbula al atacar. */
public class TiburonModel extends AnimalModel {
	private final ModelPart body, rfin, lfin, tail, tail2, fin, head, jaw;

	public TiburonModel(final ModelPart root) {
		super(root);
		body = p("body"); rfin = p("body", "right_fin"); lfin = p("body", "left_fin"); tail = p("body", "tail");
		tail2 = p("body", "tail", "tail2"); fin = p("body", "tail", "tail2", "tail_fin"); head = p("head"); jaw = p("head", "jaw");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks;
		float v = 0.6F + s.walkAnimationSpeed;
		tail.yRot += Mth.sin(t * 0.25F * v) * 0.25F; tail2.yRot += Mth.sin(t * 0.25F * v - 1) * 0.35F;
		fin.yRot += Mth.sin(t * 0.25F * v - 2) * 0.4F;
		body.yRot += Mth.sin(t * 0.25F * v + 1) * 0.05F;
		head.yRot -= Mth.sin(t * 0.25F * v + 1) * 0.05F;
		rfin.zRot += Mth.sin(t * 0.1F) * 0.1F; lfin.zRot -= Mth.sin(t * 0.1F) * 0.1F;
		head.xRot += s.xRot * Mth.DEG_TO_RAD * 0.3F; body.xRot += s.xRot * Mth.DEG_TO_RAD * 0.3F;
		jaw.xRot += 0.6F * s.valor[2] + Mth.sin(t * 0.05F) * 0.05F;
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) {
			float c = campana(a);
			jaw.xRot += 0.4F * (1 - c); head.xRot -= 0.3F * c; head.yRot += Mth.sin(a * 15) * 0.25F;
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Tiburon.ABRIR_BOCA -> {
				jaw.xRot += (0.55F + 0.08F * Mth.sin(t * 1.2F)) * e;
				head.xRot += (-0.15F) * e;
			}
			case Tiburon.BARRIDO -> {
				head.yRot += (0.5F * Mth.sin(t * 1.2F)) * e;
				tail.yRot += (0.2F * Mth.sin(t * 1.2F + 1F)) * e;
				body.yRot += (0.08F * Mth.sin(t * 1.2F + 0.5F)) * e;
			}
			case Tiburon.PLANEAR -> {
				rfin.zRot += (0.3F) * e;
				lfin.zRot += (-0.3F) * e;
				body.xRot += (-0.06F) * e;
				head.xRot += (-0.05F) * e;
			}
			case Tiburon.SACUDIR -> {
				head.yRot += (0.55F * Mth.sin(t * 6F)) * e;
				jaw.xRot += (0.3F) * e;
				body.yRot += (0.12F * Mth.sin(t * 6F + 1F)) * e;
			}
			case Tiburon.CABECEO -> {
				head.xRot += (0.3F * Mth.sin(t * 1F)) * e;
				body.xRot += (0.1F * Mth.sin(t * 1F + 0.5F)) * e;
				rfin.zRot += (0.2F * Mth.sin(t * 1F)) * e;
				lfin.zRot += (-0.2F * Mth.sin(t * 1F)) * e;
			}
			default -> {}
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}
}
