package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Caracal;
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
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Caracal.ESCUCHAR -> {
				head.xRot += (-0.15F) * e;
				head.yRot += (0.9F * Mth.sin(t * 0.12F)) * e;
				re.yRot += (0.7F * Mth.sin(t * 0.4F)) * e;
				le.yRot += (0.7F * Mth.sin(t * 0.33F + 1.7F)) * e;
				re.zRot += (-0.2F) * e;
				le.zRot += (0.2F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
			}
			case Caracal.OLFATEAR -> {
				head.xRot += (0.75F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (3F) * e;
				head.z += (-1F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.08F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case Caracal.LAMERSE_PATA -> {
				rf.xRot += (-1.6F) * e;
				rf.y += (-1F) * e;
				head.xRot += (0.7F) * e;
				head.zRot += (0.15F) * e;
				jaw.xRot += (0.15F + 0.15F * Mth.sin(t * 4F)) * e;
				body.xRot += (-0.1F) * e;
				re.zRot += (0.1F * Mth.sin(t * 0.3F)) * e;
			}
			case Caracal.ESTIRARSE -> {
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				body.xRot += (0.3F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.5F) * e;
				jaw.xRot += (0.25F * Mth.sin(t * 0.5F)) * e;
			}
			case Caracal.BOSTEZAR -> {
				head.xRot += (-0.45F) * e;
				jaw.xRot += (0.9F) * e;
				re.zRot += (0.3F) * e;
				le.zRot += (-0.3F) * e;
			}
			case Caracal.TUMBARSE -> {
				body.y += (6F) * e;
				head.y += (5.5F) * e;
				rf.y += (6.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (6.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (6.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (6.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				re.zRot += (0.2F * Mth.sin(t * 0.2F)) * e;
			}
			default -> {}
		}
	}
}
