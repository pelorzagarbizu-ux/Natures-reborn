package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Guacharo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Guácharo: pardo canela con motas blancas, pico ganchudo con cerdas, alas largas y cola larga. */
public class GuacharoModel extends Ave4Model {

	public GuacharoModel(final ModelPart root) {
		super(root); this.cuerpoVertical = true;
		aleteo = 0.7F; envergadura = 1.7F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		if (s.valor[1] <= 0) {
			rw.yScale = 0.6F; lw.yScale = 0.6F;   // posada, el ala va recogida y no cuelga hasta el suelo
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
			case Guacharo.CHILLAR -> {
				head.xRot += (-0.5F + 0.1F * Mth.sin(t * 8F)) * e;
				beak.xRot += (0.5F + 0.25F * Mth.sin(t * 8F)) * e;
				body.xRot += (-0.1F) * e;
			}
			case Guacharo.ECOLOCALIZAR -> {
				head.yRot += (0.7F * Mth.sin(t * 2F)) * e;
				head.xRot += (-0.15F + 0.08F * Mth.sin(t * 9F)) * e;
				body.yRot += (0.15F * Mth.sin(t * 2F)) * e;
			}
			case Guacharo.ESTIRAR_ALAS -> {
				rw.zRot += (1.2F + 0.08F * Mth.sin(t * 1F)) * e;
				lw.zRot += (-1.2F + -0.08F * Mth.sin(t * 1F)) * e;
				head.xRot += (-0.2F) * e;
				tail.xRot += (-0.4F) * e;
			}
			case Guacharo.ASEARSE -> {
				head.xRot += (0.9F + 0.1F * Mth.sin(t * 1.2F)) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.35F)) * e;
				rw.zRot += (0.35F + 0.08F * Mth.sin(t * 0.6F)) * e;
			}
			case Guacharo.SACUDIRSE -> {
				body.zRot += (0.12F * Mth.sin(t * 12F)) * e;
				rw.zRot += (0.3F + 0.1F * Mth.sin(t * 12F)) * e;
				lw.zRot += (-0.3F + -0.1F * Mth.sin(t * 12F)) * e;
				head.zRot += (0.1F * Mth.sin(t * 12F)) * e;
			}
			case Guacharo.ENCOGERSE -> {
				rw.zRot += (-0.3F) * e;
				lw.zRot += (0.3F) * e;
				head.xRot += (0.4F) * e;
				body.y += (0.8F) * e;
			}
			default -> {}
		}
	}
}
