package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Okapi: tímido, orejas muy móviles y lengua larguísima con la que se limpia las orejas. */
public class OkapiModel extends Cuadrupedo4Model {
	private final ModelPart lengua;

	public OkapiModel(final ModelPart root) {
		super(root);
		lengua = cab("tongue");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float l = progreso(s.especial[1], t, 50);
		lengua.visible = l >= 0;
		if (l >= 0) {
			float e = entrada(l);
			lengua.xRot -= 1.2F * e + Mth.sin(t * 0.8F) * 0.2F; lengua.zScale = 1F + e;
			head.yRot += 0.6F * e; head.zRot += 0.3F * e;
		}
		if (re != null) { re.yRot += Mth.sin(t * 0.05F) * 0.4F; le.yRot -= Mth.sin(t * 0.06F + 1) * 0.4F; }
	}
}
