package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.CabraMontes;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Cabra montés: trepa por paredes casi verticales y da topetazos. */
public class CabraMontesModel extends Cuadrupedo4Model {

	public CabraMontesModel(final ModelPart root) {
		super(root);
		topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float tr = s.valor[1];
		if (tr > 0) {
			body.xRot -= 0.7F * tr; head.xRot += 0.4F * tr;
			rf.xRot -= 1.0F * tr + Mth.sin(t * 0.6F) * 0.4F; lf.xRot -= 1.0F * tr - Mth.sin(t * 0.6F) * 0.4F;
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
			case CabraMontes.RAMONEAR -> {
				body.xRot += (-0.75F) * e;
				body.y += (-2F) * e;
				rh.xRot += (0.75F) * e;
				lh.xRot += (0.75F) * e;
				rf.xRot += (-0.5F + 0.3F * Mth.sin(t * 0.5F)) * e;
				lf.xRot += (-0.5F + 0.3F * Mth.sin(t * 0.5F + 2F)) * e;
				neck.xRot += (-0.35F) * e;
				head.xRot += (0.35F + 0.2F * Mth.sin(t * 0.7F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.3F)) * e;
			}
			case CabraMontes.OTEAR -> {
				neck.xRot += (-0.6F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.8F * Mth.sin(t * 0.09F)) * e;
				re.yRot += (0.5F * Mth.sin(t * 0.3F)) * e;
				le.yRot += (0.5F * Mth.sin(t * 0.26F + 1.2F)) * e;
				rf.xRot += (-0.2F) * e;
				rf.y += (-0.6F) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.5F)) * e;
			}
			case CabraMontes.TUMBARSE -> {
				body.y += (12F) * e;
				neck.y += (11.5F) * e;
				rf.y += (12.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (12.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (12.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (12.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				neck.xRot += (-0.25F) * e;
				head.yRot += (0.4F * Mth.sin(t * 0.04F)) * e;
				head.z += (0.2F * Mth.sin(t * 0.55F)) * e;
				re.zRot += (0.3F * Mth.sin(t * 0.17F)) * e;
			}
			case CabraMontes.RASCARSE -> {
				neck.yRot += (0.9F) * e;
				neck.xRot += (0.45F) * e;
				head.xRot += (0.3F + 0.15F * Mth.sin(t * 1.2F)) * e;
				head.zRot += (-0.3F) * e;
				body.zRot += (0.05F * Mth.sin(t * 1.2F)) * e;
				tail.zRot += (0.5F * Mth.sin(t * 0.9F)) * e;
			}
			case CabraMontes.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				neck.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case CabraMontes.SACUDIR_CABEZA -> {
				head.yRot += (0.45F * Mth.sin(t * 2.4F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 1.7F)) * e;
				tail.zRot += (0.7F * Mth.sin(t * 1.6F)) * e;
				neck.yRot += (0.15F * Mth.sin(t * 2.4F)) * e;
			}
			default -> {}
		}
	}
}
