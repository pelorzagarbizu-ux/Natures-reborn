package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.TopoNarizEstrellada;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Topo de nariz estrellada: la estrella de la nariz vibra sin parar y las manos son palas grandes. */
public class TopoNarizEstrelladaModel extends Cuadrupedo4Model {
	protected final ModelPart star;

	public TopoNarizEstrelladaModel(final ModelPart root) {
		super(root);
		ritmo = 1.2F; cria = 1.6F;
		star = p("head", "star");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		star.zRot += Mth.sin(t * 0.9F) * 0.12F; star.xRot += Mth.sin(t * 1.3F + 1) * 0.1F;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case TopoNarizEstrellada.CAVAR -> {
				rf.xRot += (0.9F * Mth.sin(t * 1.8F)) * e;
				lf.xRot += (0.9F * Mth.sin(t * 1.8F + 3.1F)) * e;
				body.xRot += (0.15F) * e;
				head.xRot += (0.4F) * e;
			}
			case TopoNarizEstrellada.OLER -> {
				star.zRot += (0.5F * Mth.sin(t * 2F)) * e;
				head.xRot += (-0.25F) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			case TopoNarizEstrellada.TOCAR_SUELO -> {
				head.xRot += (0.6F + 0.1F * Mth.sin(t * 1.5F)) * e;
				star.xRot += (0.35F * Mth.sin(t * 3F)) * e;
				body.xRot += (0.1F) * e;
			}
			case TopoNarizEstrellada.LIMPIAR_MANOS -> {
				rf.xRot += (-1.3F + 0.2F * Mth.sin(t * 1.4F)) * e;
				lf.xRot += (-1.3F + 0.2F * Mth.sin(t * 1.4F + 2F)) * e;
				head.xRot += (0.3F) * e;
				body.xRot += (-0.2F) * e;
			}
			case TopoNarizEstrellada.ESTIRARSE -> {
				body.xRot += (-0.2F) * e;
				rf.xRot += (-0.7F) * e;
				lf.xRot += (-0.7F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.3F) * e;
			}
			case TopoNarizEstrellada.ESCUCHAR -> {
				head.yRot += (0.5F * Mth.sin(t * 0.35F)) * e;
				head.xRot += (-0.2F) * e;
				star.zRot += (0.2F * Mth.sin(t * 1F)) * e;
			}
			default -> {}
		}
	}
}
