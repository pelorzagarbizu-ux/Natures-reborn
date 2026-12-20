package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Wombat;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Wombat: cava madrigueras echando tierra hacia atrás. */
public class WombatModel extends Cuadrupedo4Model {

	public WombatModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = progreso(s.especial[1], t, 70);
		if (c >= 0) {
			float e = entrada(c);
			head.xRot += 0.5F * e; body.xRot += 0.2F * e;
			rf.xRot -= (0.5F + Mth.sin(t * 2F) * 0.8F) * e; lf.xRot -= (0.5F - Mth.sin(t * 2F) * 0.8F) * e;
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
			case Wombat.OLFATEAR -> {
				head.xRot += (0.6F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.1F)) * e;
				body.xRot += (0.04F) * e;
			}
			case Wombat.RASCAR_SUELO -> {
				head.xRot += (0.5F) * e;
				body.xRot += (0.12F) * e;
				rf.xRot += (-0.5F + -0.8F * Mth.sin(t * 4F)) * e;
				lf.xRot += (-0.5F + 0.8F * Mth.sin(t * 4F)) * e;
			}
			case Wombat.ROER -> {
				head.xRot += (0.45F + 0.12F * Mth.sin(t * 6F)) * e;
				body.xRot += (0.1F) * e;
				rf.xRot += (-0.6F) * e;
				lf.xRot += (-0.6F) * e;
			}
			case Wombat.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.06F) * e;
			}
			case Wombat.ESCUCHAR -> {
				re.zRot += (0.2F * Mth.sin(t * 0.2F)) * e;
				le.zRot += (-0.2F * Mth.sin(t * 0.2F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.08F)) * e;
				head.xRot += (-0.15F) * e;
			}
			case Wombat.TUMBARSE -> {
				body.y += (3F) * e;
				head.y += (2.5F) * e;
				rf.y += (3.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (3.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (3.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (3.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			default -> {}
		}
	}
}
