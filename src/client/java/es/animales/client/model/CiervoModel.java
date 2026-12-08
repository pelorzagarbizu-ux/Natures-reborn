package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ciervo: brama con la cabeza en alto y los machos se enfrentan a cornadas. Las hembras no tienen astas. */
public class CiervoModel extends Cuadrupedo4Model {
	private final ModelPart astas;

	public CiervoModel(final ModelPart root) {
		super(root);
		astas = cab("antlers"); topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		astas.visible = s.variante == 0;
		float b = progreso(s.especial[1], t, 60);
		if (b >= 0) {   // berrea
			float e = entrada(b);
			neck.xRot -= 0.6F * e; head.xRot -= 0.7F * e; if (jaw != null) jaw.xRot += 0.5F * e;
		}
		float p = progreso(s.especial[2], t, 40);
		if (p >= 0) {   // pelea de astas
			float e = entrada(p);
			neck.xRot += 0.8F * e; head.xRot += 0.5F * e; head.zRot += Mth.sin(t * 0.9F) * 0.3F * e;
			rh.xRot += 0.3F * e; lh.xRot += 0.3F * e;
		}
	}
}
