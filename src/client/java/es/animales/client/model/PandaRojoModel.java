package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Panda rojo: se yergue, come a dos manos y se enrosca al cuello de su dueño como una bufanda. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class PandaRojoModel extends AnimadoModel {
	private final ModelPart tail;

	public PandaRojoModel(final ModelPart root) {
		super(root, "panda_rojo");
		tail = p("body", "tail");
		miraLado = 50F;
	}

	@Override
	protected boolean antes(final AnimalRenderState s) {
		if (s.valor[1] <= 0.5F && !s.subido) {
			return false;
		}
		// cruzado sobre los hombros por detrás de la nuca: la cabeza asoma por el hombro izquierdo mirando adelante, las patas
		// de delante cuelgan sobre ese hombro, las de atrás sobre el otro y la cola por el costado
		float t = s.ageInTicks;
		this.raiz.yRot = Mth.HALF_PI;
		this.raiz.z = 3.5F;
		this.raiz.y = 4.5F;
		body.y += 1.0F; body.yScale = 1F + Mth.sin(t * 0.08F) * 0.03F;
		body.zRot += 0.1F;
		head.y += 1.5F; head.z += 0.5F;
		head.yRot = -1.25F + Mth.sin(t * 0.03F) * 0.25F;
		head.xRot = 0.15F + Mth.sin(t * 0.05F) * 0.1F;
		head.zRot = Mth.sin(t * 0.04F) * 0.08F;
		float bal = Mth.sin(t * 0.06F) * 0.08F;
		rf.zRot = -1.1F + bal; lf.zRot = -1.1F - bal; rf.xRot = 0.15F; lf.xRot = -0.15F;
		rh.zRot = -1.1F - bal; lh.zRot = -1.1F + bal; rh.xRot = 0.15F; lh.xRot = -0.15F;
		rf.y += 1F; lf.y += 1F; rh.y += 1F; lh.y += 1F;
		tail.xRot = -1.45F + Mth.sin(t * 0.07F) * 0.06F; tail.yRot = 0.25F; tail.zRot = Mth.sin(t * 0.05F) * 0.1F;
		return true;
	}
}
