package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Gacela;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Gacela: brinca con las cuatro patas tiesas (stotting) y no para de mover la colita. */
public class GacelaModel extends Cuadrupedo4Model {

	public GacelaModel(final ModelPart root) {
		super(root);
		ritmo = 1.0F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		tail.yRot += Mth.sin(t * 1.3F) * 0.5F;
		float b = s.valor[1];
		if (b > 0) {   // en el aire: patas rígidas hacia abajo, lomo arqueado
			rf.xRot *= 1 - b; lf.xRot *= 1 - b; rh.xRot *= 1 - b; lh.xRot *= 1 - b;
			body.xRot -= 0.1F * b; head.xRot -= 0.3F * b; tail.xRot -= 1F * b;
		}
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		if (neck != null) neck.yRot *= 1 - e;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Gacela.SALTAR -> {
				body.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				neck.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				rf.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				lf.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				rh.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				lh.y += (-3F + 3F * Mth.sin(t * 0.5F)) * e;
				body.xRot += (-0.12F) * e;
				neck.xRot += (-0.15F) * e;
				head.xRot += (0.3F) * e;
				tail.xRot += (-0.9F) * e;
				tail.zRot += (0.8F * Mth.sin(t * 1.2F)) * e;
			}
			case Gacela.ALERTA -> {
				neck.xRot += (-0.55F) * e;
				head.xRot += (0.25F) * e;
				head.yRot += (0.8F * Mth.sin(t * 0.1F)) * e;
				re.yRot += (0.7F * Mth.sin(t * 0.3F)) * e;
				le.yRot += (0.7F * Mth.sin(t * 0.27F + 1.5F)) * e;
				rf.xRot += (-0.35F) * e;
				tail.zRot += (0.9F * Mth.sin(t * 1.3F)) * e;
			}
			case Gacela.TUMBARSE -> {
				body.y += (10F) * e;
				neck.y += (9.5F) * e;
				rf.y += (10.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (10.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (10.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (10.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				neck.xRot += (-0.2F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.04F)) * e;
				re.zRot += (0.3F * Mth.sin(t * 0.17F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.6F)) * e;
			}
			case Gacela.RASCARSE -> {
				rh.xRot += (-1.15F + 0.28F * Mth.sin(t * 1.3F)) * e;
				rh.x += (-1F) * e;
				neck.yRot += (-1F) * e;
				neck.xRot += (0.35F) * e;
				head.zRot += (-0.35F + 0.1F * Mth.sin(t * 1.3F)) * e;
				body.zRot += (0.06F) * e;
				tail.zRot += (0.8F * Mth.sin(t * 1.3F)) * e;
			}
			case Gacela.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				neck.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Gacela.ESTIRAR_PATA -> {
				lh.xRot += (0.9F + 0.08F * Mth.sin(t * 0.7F)) * e;
				lh.y += (-0.5F) * e;
				body.xRot += (-0.03F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
	}
}
