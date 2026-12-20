package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Pangolin;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pangolín: se enrolla en una bola acorazada escondiendo la cabeza bajo la cola. */
public class PangolinModel extends Cuadrupedo4Model {

	public PangolinModel(final ModelPart root) {
		super(root);
		ritmo = 1.1F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float b = s.valor[1];
		rf.visible = lf.visible = rh.visible = lh.visible = b < 0.5F;
		if (b > 0) {
			body.xRot += 1.2F * b; body.y += 3F * b;
			head.xRot += 2.0F * b; head.y += 4F * b; head.z += 3F * b;
			tail.xRot -= 2.4F * b;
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
			case Pangolin.OLFATEAR -> {
				head.xRot += (0.7F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (2F) * e;
				head.z += (-0.5F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.06F) * e;
				tail.zRot += (0.2F * Mth.sin(t * 0.3F)) * e;
			}
			case Pangolin.CAVAR -> {
				head.xRot += (0.6F) * e;
				head.y += (1.5F) * e;
				body.xRot += (0.12F) * e;
				rf.xRot += (-0.2F + 0.9F * Mth.sin(t * 0.9F)) * e;
				lf.xRot += (-0.2F + 0.9F * Mth.sin(t * 0.9F + 3.1F)) * e;
				tail.zRot += (0.15F * Mth.sin(t * 0.5F)) * e;
			}
			case Pangolin.ERGUIRSE -> {
				body.xRot += (-0.4F) * e;
				body.y += (-1F) * e;
				head.xRot += (-0.2F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.1F)) * e;
				rf.xRot += (-0.9F + 0.1F * Mth.sin(t * 1F)) * e;
				lf.xRot += (-0.9F + 0.1F * Mth.sin(t * 1F + 1.5F)) * e;
				tail.xRot += (0.3F) * e;
			}
			case Pangolin.SACUDIRSE -> {
				body.zRot += (0.1F * Mth.sin(t * 1.8F)) * e;
				head.zRot += (0.15F * Mth.sin(t * 1.8F + 1F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 1.8F + 2F)) * e;
			}
			case Pangolin.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.2F) * e;
				body.zRot += (0.05F) * e;
			}
			case Pangolin.ALERTA -> {
				head.xRot += (-0.2F) * e;
				head.yRot += (0.8F * Mth.sin(t * 0.1F)) * e;
				tail.xRot += (0.15F) * e;
				body.xRot += (-0.06F) * e;
			}
			default -> {}
		}
	}
}
