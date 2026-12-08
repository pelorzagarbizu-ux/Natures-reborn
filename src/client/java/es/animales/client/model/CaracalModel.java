package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Caracal: orejas con penacho siempre en movimiento y salto vertical para cazar pájaros al vuelo. */
public class CaracalModel extends Cuadrupedo4Model {

	public CaracalModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		re.zRot -= Mth.sin(t * 0.3F) * 0.15F; le.zRot += Mth.sin(t * 0.3F + 1) * 0.15F;
		float salto = s.valor[1];
		if (salto > 0) {
			body.xRot -= 0.9F * salto; rf.xRot -= 2.2F * salto; lf.xRot -= 2.2F * salto; rf.zRot += 0.3F * salto; lf.zRot -= 0.3F * salto;
			head.xRot -= 0.5F * salto; jaw.xRot += 0.6F * salto;
		}
	}
}
