package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Equidna: mete el hocico en el suelo sacando la lengua y se entierra hasta las púas si se asusta. */
public class EquidnaModel extends Cuadrupedo4Model {
	private final ModelPart lengua, huevo;

	public EquidnaModel(final ModelPart root) {
		super(root);
		lengua = cab("tongue"); huevo = p("body", "egg"); ritmo = 1.3F; amp = 0.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float l = progreso(s.especial[1], t, 50);
		lengua.visible = l >= 0;
		if (l >= 0) {
			float e = entrada(l);
			head.xRot += 0.6F * e; lengua.zScale = 1F + Math.max(0, Mth.sin(t * 1.5F)) * 1.5F;
		}
		huevo.visible = s.valor[2] > 0.5F;   // el huevo asoma en la bolsa
		float b = s.valor[1];
		if (b > 0) {
			body.y += 2.5F * b; head.y += 3F * b; head.xRot += 0.5F * b;
			rf.y += 3F * b; lf.y += 3F * b; rh.y += 3F * b; lh.y += 3F * b;
		}
	}
}
