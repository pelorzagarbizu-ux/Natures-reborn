package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Puma;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Puma: acecha pegado al suelo y salta con las garras por delante. */
public class PumaModel extends Cuadrupedo4Model {

	public PumaModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float ag = s.valor[0], salto = s.valor[1];
		if (ag > 0) {
			body.y += 3F * ag; head.y += 3F * ag; rf.y += 2F * ag; lf.y += 2F * ag;
			rf.xRot -= 0.5F * ag; lf.xRot -= 0.5F * ag; rh.xRot += 0.5F * ag; lh.xRot += 0.5F * ag;
			tail.yRot += Mth.sin(t * 0.5F) * 0.3F * ag;
		}
		if (salto > 0) {
			rf.xRot -= 1.4F * salto; lf.xRot -= 1.4F * salto; rh.xRot += 1.0F * salto; lh.xRot += 1.0F * salto;
			jaw.xRot += 0.5F * salto; tail.xRot += 0.3F * salto;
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
			case Puma.ESCUCHAR -> {
				head.xRot += (-0.2F) * e;
				head.yRot += (0.8F * Mth.sin(t * 0.12F)) * e;
				re.yRot += (0.7F * Mth.sin(t * 0.35F)) * e;
				le.yRot += (0.7F * Mth.sin(t * 0.29F + 1.7F)) * e;
				rf.xRot += (-0.3F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
			}
			case Puma.OLFATEAR -> {
				head.xRot += (0.75F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (3F) * e;
				head.z += (-1F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.08F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case Puma.AFILAR_GARRAS -> {
				body.xRot += (-0.5F) * e;
				body.y += (-2F) * e;
				head.xRot += (-0.3F) * e;
				rf.xRot += (-2.3F + 0.5F * Mth.sin(t * 2.4F)) * e;
				lf.xRot += (-2.3F + 0.5F * Mth.sin(t * 2.4F + 3.1F)) * e;
				rf.y += (-3F) * e;
				lf.y += (-3F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			case Puma.ESTIRARSE -> {
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				body.xRot += (0.3F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.6F) * e;
				jaw.xRot += (0.25F * Mth.sin(t * 0.5F)) * e;
			}
			case Puma.BOSTEZAR -> {
				head.xRot += (-0.45F) * e;
				jaw.xRot += (0.9F) * e;
				re.zRot += (0.3F) * e;
				le.zRot += (-0.3F) * e;
			}
			case Puma.TUMBARSE -> {
				body.y += (8F) * e;
				head.y += (7.5F) * e;
				rf.y += (8.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (8.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (8.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (8.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				re.zRot += (0.2F * Mth.sin(t * 0.2F)) * e;
				tail.zRot += (0.2F * Mth.sin(t * 0.2F)) * e;
			}
			default -> {}
		}
	}
}
