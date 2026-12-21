package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Huron;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Hurón: cuerpo larguísimo, patas cortas, antifaz oscuro, orejas redondas y cola fina. */
public class HuronModel extends Cuadrupedo4Model {

	public HuronModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F; cria = 1.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Huron.OLFATEAR -> {
				head.xRot += (0.35F + 0.12F * Mth.sin(t * 3F)) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.8F)) * e;
			}
			case Huron.BAILE_DE_GUERRA -> {
				body.y += (-1F) * e;
				body.xRot += (-0.1F + 0.1F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.3F * Mth.sin(t * 5F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 5F)) * e;
				rf.y += (-1F + 0.8F * Mth.sin(t * 5F)) * e;
			}
			case Huron.RASCARSE -> {
				lh.xRot += (-0.9F + 0.5F * Mth.sin(t * 6F)) * e;
				head.zRot += (0.2F) * e;
			}
			case Huron.SACUDIRSE -> {
				body.zRot += (0.15F * Mth.sin(t * 9F)) * e;
				head.zRot += (0.25F * Mth.sin(t * 9F)) * e;
				tail.yRot += (0.5F * Mth.sin(t * 9F)) * e;
			}
			case Huron.ESTIRARSE -> {
				body.xRot += (0.15F) * e;
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.4F) * e;
				tail.xRot += (-0.3F) * e;
			}
			case Huron.ERGUIRSE -> {
				body.xRot += (-0.7F) * e;
				body.y += (-2F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.4F)) * e;
				rf.xRot += (-0.4F) * e;
				lf.xRot += (-0.4F) * e;
				tail.xRot += (0.4F) * e;
			}
			case Huron.ENROSCARSE -> {
				body.y += (2F) * e;
				head.xRot += (0.5F) * e;
				head.yRot += (0.8F) * e;
				tail.yRot += (0.08F * Mth.sin(t * 0.6F)) * e;
				tail.xRot += (-0.4F) * e;
			}
			default -> {}
		}
	}
}
