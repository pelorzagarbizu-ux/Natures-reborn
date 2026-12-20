package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Equidna;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Equidna: mete el hocico en el suelo sacando la lengua y se entierra hasta las púas si se asusta. */
public class EquidnaModel extends Cuadrupedo4Model {
	private final ModelPart lengua, huevo;

	public EquidnaModel(final ModelPart root) {
		super(root);
		lengua = cab("tongue"); huevo = p("body", "egg"); ritmo = 1.3F; amp = 0.6F;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float l = progreso(s.especial[1], t, 50);
		lengua.visible = l >= 0;
		if (l >= 0) {
			float e = entrada(l);
			head.xRot += 0.6F * e; lengua.zScale = 1F + Math.max(0, Mth.sin(t * 1.5F)) * 1.5F;
		}
		huevo.visible = s.valor[2] > 0.5F;   // el huevo asoma en la bolsa
		float b = s.valor[1];
		if (b > 0) {
			body.y += 2.5F * b; head.y += 3F * b; head.xRot += 0.5F * b;
			rf.y += 3F * b; lf.y += 3F * b; rh.y += 3F * b; lh.y += 3F * b;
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
			case Equidna.OLFATEAR -> {
				head.xRot += (0.5F + 0.12F * Mth.sin(t * 1.8F)) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.1F)) * e;
				body.xRot += (0.04F) * e;
			}
			case Equidna.BUSCAR_HORMIGAS -> {
				head.xRot += (0.8F + 0.1F * Mth.sin(t * 5F)) * e;
				body.xRot += (0.1F) * e;
				rf.xRot += (-0.4F + 0.5F * Mth.sin(t * 3F)) * e;
				lf.xRot += (-0.4F + -0.5F * Mth.sin(t * 3F)) * e;
			}
			case Equidna.RASCARSE -> {
				lh.xRot += (-1.2F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.15F) * e;
				body.zRot += (0.05F) * e;
			}
			case Equidna.ALERTA -> {
				head.xRot += (-0.3F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.09F)) * e;
				body.xRot += (-0.08F) * e;
			}
			case Equidna.TUMBARSE -> {
				body.y += (1F) * e;
				head.y += (0.5F) * e;
				rf.y += (1.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (1.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (1.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (1.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			default -> {}
		}
	}
}
