package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Anaconda;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Anaconda: se enrosca apretando a su presa. */
public class AnacondaModel extends Serpiente4Model {
	private final ModelPart jaw, mid, rear;

	public AnacondaModel(final ModelPart root) {
		super(root);
		this.jaw = p("body", "head", "jaw");
		this.mid = this.seg[5]; this.rear = this.seg[11];
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float c = s.valor[1];
		if (c > 0) {
			for (int i = 0; i < seg.length; i++) { seg[i].yRot += 0.75F * c; seg[i].zRot += 0.1F * c; }
			head.xRot -= 0.2F * c;
			jaw.xRot += 0.2F * c;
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
			case Anaconda.ERGUIRSE -> {
				head.y += (-4F) * e;
				head.xRot += (-0.3F) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.7F)) * e;
				mid.xRot += (-0.06F) * e;
			}
			case Anaconda.OTEAR -> {
				head.y += (-2F) * e;
				head.yRot += (0.8F * Mth.sin(t * 1.2F)) * e;
				mid.yRot += (0.25F * Mth.sin(t * 1.2F + 1F)) * e;
			}
			case Anaconda.BOSTEZAR -> {
				jaw.xRot += (0.5F + 0.06F * Mth.sin(t * 1.2F)) * e;
				head.xRot += (-0.2F) * e;
				head.y += (-1.5F) * e;
			}
			case Anaconda.ONDULAR -> {
				mid.yRot += (0.5F * Mth.sin(t * 0.9F)) * e;
				rear.yRot += (0.7F * Mth.sin(t * 0.9F + -1.2F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.9F + 1F)) * e;
			}
			case Anaconda.ENROSCARSE -> {
				mid.yRot += (0.5F) * e;
				rear.yRot += (0.6F) * e;
				head.yRot += (-0.4F) * e;
				head.y += (-1F) * e;
			}
			default -> {}
		}
	}
}
