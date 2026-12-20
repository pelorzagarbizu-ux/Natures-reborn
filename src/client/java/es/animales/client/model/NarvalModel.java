package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Narval;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Narval: se gira panza arriba y cruza los colmillos con otros narvales. */
public class NarvalModel extends Cetaceo4Model {
	private final ModelPart colmillo, rfin, lfin;

	public NarvalModel(final ModelPart root) {
		super(root);
		colmillo = p("body", "head", "tusk"); rfin = rf; lfin = lf;
		frec = 0.22F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 50);
		if (c >= 0) { body.zRot += Mth.PI * entrada(c); }
		float x = progreso(s.especial[2], t, 50);
		if (x >= 0) {   // cruza colmillos con otro narval
			float e = entrada(x);
			head.yRot += Mth.sin(t * 0.5F) * 0.35F * e; head.xRot -= 0.25F * e; body.xRot -= 0.3F * e;
		}
		head.yRot += Mth.sin(t * 0.06F) * 0.05F;
		float a = progreso(s.ataque, t, 10);
		if (a >= 0) { head.xRot -= 0.4F * campana(a); body.xRot -= 0.2F * campana(a); }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Narval.PLANEAR -> {
				rfin.zRot += (0.3F) * e;
				lfin.zRot += (-0.3F) * e;
				body.xRot += (-0.05F) * e;
				head.xRot += (-0.05F) * e;
			}
			case Narval.ESGRIMA -> {
				head.yRot += (0.5F * Mth.sin(t * 2.5F)) * e;
				head.xRot += (-0.3F) * e;
				body.xRot += (-0.15F) * e;
			}
			case Narval.ECOLOCALIZAR -> {
				head.xRot += (0.06F * Mth.sin(t * 8F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 1F)) * e;
			}
			case Narval.ESTIRARSE -> {
				body.xRot += (-0.15F) * e;
				tail.xRot += (-0.45F) * e;
				head.xRot += (-0.25F) * e;
			}
			case Narval.BALANCEO -> {
				body.zRot += (0.5F * Mth.sin(t * 1F)) * e;
				rfin.zRot += (0.2F + 0.2F * Mth.sin(t * 1F)) * e;
				lfin.zRot += (-0.2F + -0.2F * Mth.sin(t * 1F)) * e;
			}
			case Narval.CABECEO -> {
				head.xRot += (0.3F * Mth.sin(t * 1F)) * e;
				body.xRot += (0.08F * Mth.sin(t * 1F + 0.5F)) * e;
			}
			default -> {}
		}
	}
}
