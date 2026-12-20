package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Puercoespin;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Puercoespín: eriza las púas y las sacude haciendo ruido cuando se siente amenazado. */
public class PuercoespinModel extends Cuadrupedo4Model {
	private final ModelPart puas, puasD, puasI;

	public PuercoespinModel(final ModelPart root) {
		super(root);
		puas = p("body", "quills"); puasD = p("body", "right_quills"); puasI = p("body", "left_quills");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float e = s.valor[1];
		float vibra = e > 0 ? Mth.sin(t * 2.5F) * 0.06F * e : 0;
		puas.xRot += 0.8F * e + vibra; puasD.zRot -= 0.6F * e + vibra; puasI.zRot += 0.6F * e + vibra;
		if (e > 0) { head.xRot += 0.4F * e; body.yRot += Mth.sin(t * 0.3F) * 0.1F * e; }
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Puercoespin.OLFATEAR -> {
				head.xRot += (0.6F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (1.5F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.05F) * e;
			}
			case Puercoespin.ROER -> {
				body.xRot += (-0.3F) * e;
				body.y += (-1F) * e;
				head.xRot += (0.3F + 0.12F * Mth.sin(t * 6F)) * e;
				rf.xRot += (-1.2F) * e;
				lf.xRot += (-1.2F) * e;
				puas.xRot += (0.15F) * e;
			}
			case Puercoespin.SACUDIR_PUAS -> {
				puas.xRot += (0.35F + 0.12F * Mth.sin(t * 3F)) * e;
				puasD.zRot += (-0.35F + -0.12F * Mth.sin(t * 3F)) * e;
				puasI.zRot += (0.35F + 0.12F * Mth.sin(t * 3F)) * e;
				body.zRot += (0.05F * Mth.sin(t * 2F)) * e;
			}
			case Puercoespin.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.05F) * e;
			}
			case Puercoespin.ALERTA -> {
				head.xRot += (-0.2F) * e;
				head.yRot += (0.8F * Mth.sin(t * 0.1F)) * e;
				puas.xRot += (0.3F) * e;
				puasD.zRot += (-0.2F) * e;
				puasI.zRot += (0.2F) * e;
			}
			case Puercoespin.TUMBARSE -> {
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
				puas.xRot += (0.05F * Mth.sin(t * 0.08F)) * e;
			}
			default -> {}
		}
	}
}
