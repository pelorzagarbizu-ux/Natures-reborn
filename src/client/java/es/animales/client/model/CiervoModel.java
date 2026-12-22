package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Ciervo;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ciervo: brama con la cabeza en alto y los machos se enfrentan a cornadas. Las hembras no tienen astas. */
public class CiervoModel extends Cuadrupedo4Model {
	private final ModelPart astas;

	public CiervoModel(final ModelPart root) {
		super(root);
		astas = cab("antlers"); topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		astas.visible = s.variante != Ciervo.VARIANTE_HEMBRA;
		float p = progreso(s.especial[2], t, 40);
		if (p >= 0) {   // pelea de astas
			float e = entrada(p);
			neck.xRot += 0.8F * e; head.xRot += 0.5F * e; head.zRot += Mth.sin(t * 0.9F) * 0.3F * e;
			rh.xRot += 0.3F * e; lh.xRot += 0.3F * e;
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
			case Ciervo.BERREAR -> {
				neck.xRot += (-0.15F + 0.04F * Mth.sin(t * 0.5F)) * e;
				head.xRot += (-0.85F + 0.07F * Mth.sin(t * 1.3F)) * e;
				body.xRot += (-0.06F) * e;
				tail.xRot += (0.5F) * e;
				lf.xRot += (-0.15F) * e;
			}
			case Ciervo.FROTAR -> {
				neck.xRot += (0.55F + 0.2F * Mth.sin(t * 0.55F)) * e;
				head.xRot += (0.45F) * e;
				head.zRot += (0.45F * Mth.sin(t * 0.55F)) * e;
				neck.yRot += (0.3F * Mth.sin(t * 0.28F)) * e;
				rh.xRot += (0.25F) * e;
				lh.xRot += (0.25F) * e;
			}
			case Ciervo.TUMBARSE -> {
				body.y += (9F) * e;
				neck.y += (8.5F) * e;
				rf.y += (9.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (9.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (9.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (9.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				neck.xRot += (-0.15F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.035F)) * e;
				head.z += (0.2F * Mth.sin(t * 0.55F)) * e;
				re.zRot += (0.25F * Mth.sin(t * 0.17F)) * e;
			}
			case Ciervo.SACUDIRSE -> {
				body.zRot += (0.2F * Mth.sin(t * 1.7F)) * e;
				neck.zRot += (0.25F * Mth.sin(t * 1.7F + 0.9F)) * e;
				head.zRot += (0.45F * Mth.sin(t * 1.7F + 1.8F)) * e;
				tail.zRot += (0.8F * Mth.sin(t * 1.7F + 2.5F)) * e;
				neck.xRot += (0.35F) * e;
				re.zRot += (0.5F * Mth.sin(t * 2.1F)) * e;
				le.zRot += (0.5F * Mth.sin(t * 2.1F + 1F)) * e;
			}
			case Ciervo.ALZAR_CABEZA -> {
				neck.xRot += (-0.5F + 0.04F * Mth.sin(t * 0.4F)) * e;
				head.xRot += (-0.15F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.35F)) * e;
				tail.xRot += (0.3F) * e;
			}
			case Ciervo.ESTIRAR_PATA -> {
				lh.xRot += (0.9F + 0.08F * Mth.sin(t * 0.7F)) * e;
				lh.y += (-0.5F) * e;
				body.xRot += (-0.03F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			default -> {}
		}
		this.rodillas(e);
	}
}
