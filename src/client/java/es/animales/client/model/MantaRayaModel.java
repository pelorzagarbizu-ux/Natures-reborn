package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Manta raya: aleteo lento en dos tramos (la punta va con retraso), cuernos cefálicos, cola, y salto fuera del agua. */
public class MantaRayaModel extends AnimalModel {
	private final ModelPart body, rw, lw, rt, lt, rh, lh, tail;

	public MantaRayaModel(final ModelPart root) {
		super(root);
		body = p("body"); rw = p("body", "right_wing"); lw = p("body", "left_wing");
		rt = p("body", "right_wing", "right_wing_tip"); lt = p("body", "left_wing", "left_wing_tip");
		rh = p("body", "head", "right_horn"); lh = p("body", "head", "left_horn"); tail = p("body", "tail");
	}

	@Override
	public void setupAnim(final AnimalRenderState s) {
		super.setupAnim(s);
		float t = s.ageInTicks, salto = s.valor[1];
		float a = Mth.sin(t * 0.12F), b = Mth.sin(t * 0.12F - 0.9F);
		rw.zRot += a * 0.45F; lw.zRot -= a * 0.45F;
		rt.zRot += b * 0.55F; lt.zRot -= b * 0.55F;
		body.y -= a * 1.2F;
		rh.xRot += Mth.sin(t * 0.2F) * 0.15F; lh.xRot += Mth.sin(t * 0.2F + 1) * 0.15F;
		tail.yRot += Mth.sin(t * 0.1F) * 0.2F;
		if (salto > 0) {   // en el aire: aletas abiertas del todo y algo de giro
			body.xRot -= 0.4F * salto; body.zRot += 0.25F * salto;
			rw.zRot = -0.2F * salto; lw.zRot = 0.2F * salto;
		}
	}
}
