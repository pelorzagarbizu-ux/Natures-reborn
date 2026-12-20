package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Frailecillo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Frailecillo: guarda varios peces a la vez en el pico y anda bamboleándose. */
public class FrailecilloModel extends Ave4Model {
	private final ModelPart peces;

	public FrailecilloModel(final ModelPart root) {
		super(root);
		peces = p("head", "beak", "fish"); ritmo = 1.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		peces.visible = s.valor[2] > 0;
		body.zRot += Mth.cos(s.walkAnimationPos * 1.6F) * 0.12F * s.walkAnimationSpeed;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Frailecillo.ALETEAR_DE_PIE -> {
				rw.zRot += (0.6F + 0.7F * Mth.sin(t * 9F)) * e;
				lw.zRot += (-0.6F + -0.7F * Mth.sin(t * 9F)) * e;
				body.xRot += (-0.15F) * e;
			}
			case Frailecillo.SACUDIR_CABEZA -> {
				head.yRot += (0.5F * Mth.sin(t * 8F)) * e;
				head.zRot += (0.12F * Mth.sin(t * 8F)) * e;
			}
			case Frailecillo.ALISARSE -> {
				head.xRot += (0.7F) * e;
				head.yRot += (0.8F) * e;
				rw.zRot += (0.2F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Frailecillo.MIRAR_AL_LADO -> {
				head.yRot += (0.9F * Mth.sin(t * 0.7F)) * e;
				head.zRot += (0.15F * Mth.sin(t * 0.7F)) * e;
			}
			case Frailecillo.RASCARSE -> {
				rl.xRot += (-1.2F + 0.45F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.25F) * e;
				body.zRot += (0.1F) * e;
			}
			case Frailecillo.ERGUIRSE -> {
				body.xRot += (-0.25F) * e;
				head.xRot += (-0.35F) * e;
				rw.zRot += (0.3F) * e;
				lw.zRot += (-0.3F) * e;
			}
			default -> {}
		}
	}
}
