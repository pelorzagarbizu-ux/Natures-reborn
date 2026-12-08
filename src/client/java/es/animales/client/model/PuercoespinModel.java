package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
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
	}
}
