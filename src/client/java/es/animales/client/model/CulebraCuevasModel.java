package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.CulebraCuevas;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Culebra de cuevas: cuerpo largo y bajo de escamas oscuras con bandas claras y cabeza triangular. */
public class CulebraCuevasModel extends Cuadrupedo4Model {
	protected final ModelPart tailMid;

	public CulebraCuevasModel(final ModelPart root) {
		super(root);
		tailMid = p("body", "tail", "tail_mid");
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
			case CulebraCuevas.AGITAR_COLA -> {
				tail.yRot += (0.6F * Mth.sin(t * 3F)) * e;
				tailMid.yRot += (0.5F * Mth.sin(t * 3F + 1F)) * e;
			}
			case CulebraCuevas.CABECEAR -> {
				head.xRot += (-0.1F + 0.25F * Mth.sin(t * 1.6F)) * e;
				rf.xRot += (-0.3F + 0.15F * Mth.sin(t * 1.6F)) * e;
				lf.xRot += (-0.3F + 0.15F * Mth.sin(t * 1.6F)) * e;
			}
			case CulebraCuevas.OTEAR -> {
				head.xRot += (-0.45F) * e;
				body.xRot += (-0.12F) * e;
				head.yRot += (0.45F * Mth.sin(t * 0.35F)) * e;
			}
			case CulebraCuevas.LIMPIARSE_OJO -> {
				rf.xRot += (-1.2F + 0.2F * Mth.sin(t * 1.8F)) * e;
				head.xRot += (0.2F) * e;
				head.zRot += (0.2F) * e;
			}
			case CulebraCuevas.ESTIRARSE -> {
				body.xRot += (-0.15F) * e;
				rf.xRot += (-0.6F) * e;
				lf.xRot += (-0.6F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.3F) * e;
			}
			case CulebraCuevas.DESCANSAR -> {
				body.y += (0.8F) * e;
				head.xRot += (0.2F) * e;
				tail.yRot += (0.3F) * e;
			}
			default -> {}
		}
	}
}
