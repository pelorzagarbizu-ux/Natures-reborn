package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Fenec;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Fénec: orejas gigantes que giran como radares y excava en la arena con las patas delanteras. */
public class FenecModel extends Cuadrupedo4Model {

	public FenecModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F; cria = 1.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		re.yRot += Mth.sin(t * 0.07F) * 0.5F; le.yRot -= Mth.sin(t * 0.08F + 2) * 0.5F;
		float c = progreso(s.especial[1], t, 60);
		if (c >= 0) {
			float e = entrada(c);
			head.xRot += 0.6F * e; body.xRot += 0.3F * e;
			rf.xRot -= (0.6F + Mth.sin(t * 2.2F) * 0.7F) * e; lf.xRot -= (0.6F - Mth.sin(t * 2.2F) * 0.7F) * e;
			tail.xRot -= 0.5F * e;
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
			case Fenec.ESCUCHAR -> {
				head.xRot += (-0.15F) * e;
				head.yRot += (0.9F * Mth.sin(t * 0.12F)) * e;
				re.zRot += (-0.25F + 0.15F * Mth.sin(t * 0.4F)) * e;
				le.zRot += (0.25F + -0.15F * Mth.sin(t * 0.33F + 1.7F)) * e;
				tail.zRot += (0.2F * Mth.sin(t * 0.3F)) * e;
			}
			case Fenec.OLFATEAR -> {
				head.xRot += (0.7F + 0.12F * Mth.sin(t * 1.8F)) * e;
				head.y += (1.5F) * e;
				head.z += (-0.5F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.08F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case Fenec.RASCARSE -> {
				lh.xRot += (-1.3F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.3F) * e;
				head.xRot += (0.25F) * e;
				body.zRot += (0.06F) * e;
				re.zRot += (0.2F * Mth.sin(t * 5F)) * e;
			}
			case Fenec.SACUDIRSE -> {
				body.zRot += (0.18F * Mth.sin(t * 1.6F)) * e;
				head.zRot += (0.25F * Mth.sin(t * 1.6F + 1F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 1.6F)) * e;
				re.zRot += (0.3F * Mth.sin(t * 1.6F)) * e;
				le.zRot += (-0.3F * Mth.sin(t * 1.6F)) * e;
			}
			case Fenec.ESTIRARSE -> {
				rf.xRot += (-1F) * e;
				lf.xRot += (-1F) * e;
				body.xRot += (0.3F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.5F) * e;
				jaw.xRot += (0.25F * Mth.sin(t * 0.5F)) * e;
			}
			case Fenec.TUMBARSE -> {
				body.y += (3F) * e;
				head.y += (2.5F) * e;
				rf.y += (3.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (3.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (3.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (3.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				re.zRot += (0.2F * Mth.sin(t * 0.2F)) * e;
				tail.xRot += (0.8F) * e;
			}
			default -> {}
		}
	}
}
