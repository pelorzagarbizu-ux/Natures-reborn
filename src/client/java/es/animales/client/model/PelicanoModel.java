package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Pelicano;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Pelícano: zambulle el pico y la bolsa se hincha llena de agua y peces. */
public class PelicanoModel extends Ave4Model {
	private final ModelPart bolsa;

	public PelicanoModel(final ModelPart root) {
		super(root);
		bolsa = p("neck", "head", "beak", "pouch"); ritmo = 1.0F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float g = progreso(s.especial[2], t, 40);
		if (g >= 0) {
			float e = entrada(g);
			neck.xRot += 1.4F * e; head.xRot += 0.6F * e;
			bolsa.yScale = 1F + 1.2F * Math.max(0, g - 0.3F) / 0.7F;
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
			case Pelicano.ALISARSE -> {
				neck.xRot += (0.45F) * e;
				neck.yRot += (0.9F) * e;
				head.xRot += (0.5F + 0.15F * Mth.sin(t * 3F)) * e;
				rw.zRot += (0.15F + 0.08F * Mth.sin(t * 3F)) * e;
			}
			case Pelicano.ESTIRAR_ALAS -> {
				rw.zRot += (1.2F + 0.08F * Mth.sin(t * 1F)) * e;
				lw.zRot += (-1.2F + -0.08F * Mth.sin(t * 1F)) * e;
				neck.xRot += (-0.4F) * e;
				body.xRot += (-0.1F) * e;
			}
			case Pelicano.SACUDIR_PLUMAS -> {
				body.zRot += (0.08F * Mth.sin(t * 6F)) * e;
				rw.zRot += (0.2F + 0.15F * Mth.sin(t * 6F)) * e;
				lw.zRot += (-0.2F + -0.15F * Mth.sin(t * 6F)) * e;
				tail.xRot += (0.2F * Mth.sin(t * 5F)) * e;
			}
			case Pelicano.DESCANSAR_PICO -> {
				neck.xRot += (0.9F) * e;
				head.xRot += (0.7F) * e;
				body.y += (0.5F) * e;
			}
			case Pelicano.MIRAR_AL_LADO -> {
				head.yRot += (0.9F * Mth.sin(t * 0.7F)) * e;
				neck.zRot += (0.12F * Mth.sin(t * 0.7F)) * e;
			}
			case Pelicano.RASCARSE -> {
				rl.xRot += (-1F + 0.45F * Mth.sin(t * 4F)) * e;
				body.zRot += (0.1F) * e;
				head.zRot += (0.2F) * e;
			}
			default -> {}
		}
	}
}
