package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Salangana;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Salangana: pardo oscuro con vientre claro, alas largas y estrechas, cola con muesca y pico diminuto. */
public class SalanganaModel extends Ave4Model {

	public SalanganaModel(final ModelPart root) {
		super(root); this.cuerpoVertical = true;
		aleteo = 1.1F; envergadura = 1.9F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		if (s.valor[1] <= 0) {
			rw.yScale = 0.36F; lw.yScale = 0.36F;   // posada, el ala va recogida y no cuelga hasta el suelo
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
			case Salangana.CHASQUEAR -> {
				head.yRot += (0.6F * Mth.sin(t * 2F)) * e;
				head.xRot += (-0.15F + 0.08F * Mth.sin(t * 10F)) * e;
			}
			case Salangana.TRINAR -> {
				head.xRot += (-0.45F + 0.1F * Mth.sin(t * 9F)) * e;
				beak.xRot += (0.5F + 0.3F * Mth.sin(t * 9F)) * e;
			}
			case Salangana.ESTIRAR_ALAS -> {
				rw.zRot += (1.2F + 0.08F * Mth.sin(t * 1F)) * e;
				lw.zRot += (-1.2F + -0.08F * Mth.sin(t * 1F)) * e;
				tail.xRot += (-0.4F) * e;
			}
			case Salangana.ASEARSE -> {
				head.xRot += (0.9F + 0.1F * Mth.sin(t * 1.3F)) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.35F)) * e;
			}
			case Salangana.SACUDIRSE -> {
				body.zRot += (0.14F * Mth.sin(t * 13F)) * e;
				rw.zRot += (0.3F + 0.1F * Mth.sin(t * 13F)) * e;
				lw.zRot += (-0.3F + -0.1F * Mth.sin(t * 13F)) * e;
			}
			case Salangana.ENCOGERSE -> {
				rw.zRot += (-0.3F) * e;
				lw.zRot += (0.3F) * e;
				head.xRot += (0.4F) * e;
				body.y += (0.6F) * e;
			}
			default -> {}
		}
	}
}
