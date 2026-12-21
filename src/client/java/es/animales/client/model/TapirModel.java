package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Tapir;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Tapir: trompa que no para de olfatear y nada con las patas. */
public class TapirModel extends Cuadrupedo4Model {
	private final ModelPart trompa;

	public TapirModel(final ModelPart root) {
		super(root);
		trompa = cab("trunk");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		trompa.xRot += Mth.sin(t * 0.2F) * 0.2F; trompa.yRot += Mth.sin(t * 0.13F) * 0.25F;
		float o = progreso(s.especial[1], t, 40);
		if (o >= 0) {
			head.xRot -= 0.5F * entrada(o); trompa.xRot -= (0.8F + Mth.sin(t * 1.2F) * 0.3F) * entrada(o);
		}
		float n = s.valor[1];
		if (n > 0) {   // nadando
			body.y += 2F * n; head.y += 2F * n;
			rf.xRot = Mth.sin(t * 0.4F) * 0.8F; lf.xRot = -Mth.sin(t * 0.4F) * 0.8F;
			rh.xRot = -Mth.sin(t * 0.4F) * 0.8F; lh.xRot = Mth.sin(t * 0.4F) * 0.8F;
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
			case Tapir.REVOLCARSE -> {
				body.y += (5F) * e;
				head.y += (4.5F) * e;
				rf.y += (5.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (5.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (5.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (5.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				rf.xRot += (0.5F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 0.45F + 2F)) * e;
				trompa.xRot += (0.3F * Mth.sin(t * 0.6F)) * e;
				float ang = (1.1F + 0.5F * Mth.sin(t * 0.25F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			case Tapir.TUMBARSE -> {
				body.y += (5F) * e;
				head.y += (4.5F) * e;
				rf.y += (5.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (5.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (5.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (5.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				head.xRot += (0.3F) * e;
				head.yRot += (0.2F * Mth.sin(t * 0.03F)) * e;
				trompa.xRot += (0.1F * Mth.sin(t * 0.1F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
			}
			case Tapir.RAMONEAR -> {
				head.xRot += (-0.55F) * e;
				head.y += (-1F) * e;
				head.yRot += (0.3F * Mth.sin(t * 0.1F)) * e;
				trompa.xRot += (-0.7F + 0.5F * Mth.sin(t * 0.9F)) * e;
				body.xRot += (-0.06F) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			case Tapir.OLFATEAR_AIRE -> {
				head.xRot += (-0.35F) * e;
				head.yRot += (0.7F * Mth.sin(t * 0.12F)) * e;
				trompa.xRot += (-0.5F + 0.45F * Mth.sin(t * 1.6F)) * e;
				trompa.yRot += (0.4F * Mth.sin(t * 0.8F)) * e;
				tail.zRot += (0.3F * Mth.sin(t * 0.4F)) * e;
			}
			case Tapir.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Tapir.SACUDIR_CABEZA -> {
				head.yRot += (0.45F * Mth.sin(t * 2.4F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 1.7F)) * e;
				tail.zRot += (0.7F * Mth.sin(t * 1.6F)) * e;
			}
			default -> {}
		}
	}
}
