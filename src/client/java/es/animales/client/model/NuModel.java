package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Nu;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Ñu: pasta en manada y sacude la cabeza con la barba al viento. */
public class NuModel extends Cuadrupedo4Model {

	public NuModel(final ModelPart root) {
		super(root);
		topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float g = progreso(s.especial[1], t, 20);
		if (g >= 0) { head.zRot += Mth.sin(g * 18F) * 0.4F * campana(g); neck.yRot += Mth.sin(g * 12F) * 0.2F * campana(g); }
		if (s.valor[1] > 0) { neck.xRot += 0.2F * s.valor[1]; }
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
			case Nu.BRINCAR -> {
				body.y += (-3F + 3F * Mth.sin(t * 0.55F)) * e;
				neck.y += (-3F + 3F * Mth.sin(t * 0.55F)) * e;
				body.xRot += (0.3F * Mth.sin(t * 0.55F + 1.6F)) * e;
				neck.xRot += (0.4F + 0.3F * Mth.sin(t * 0.55F)) * e;
				rf.y += (-3F + 3F * Mth.sin(t * 0.55F)) * e;
				lf.y += (-3F + 3F * Mth.sin(t * 0.55F)) * e;
				rh.y += (-3.5F + 3.5F * Mth.sin(t * 0.55F)) * e;
				lh.y += (-3.5F + 3.5F * Mth.sin(t * 0.55F)) * e;
				rf.xRot += (-0.3F + 0.7F * Mth.sin(t * 0.55F)) * e;
				lf.xRot += (0.2F + 0.7F * Mth.sin(t * 0.55F + 1F)) * e;
				rh.xRot += (0.5F + 0.6F * Mth.sin(t * 0.55F + 3.1F)) * e;
				lh.xRot += (0.3F + 0.6F * Mth.sin(t * 0.55F + 3.6F)) * e;
				tail.zRot += (0.9F * Mth.sin(t * 0.8F)) * e;
				tail.xRot += (0.7F) * e;
			}
			case Nu.BEBER -> {
				neck.xRot += (0.95F + 0.04F * Mth.sin(t * 0.3F)) * e;
				neck.y += (2F) * e;
				head.xRot += (-0.1F + 0.07F * Mth.sin(t * 0.6F)) * e;
				rf.zRot += (0.16F) * e;
				lf.zRot += (-0.16F) * e;
				body.xRot += (0.1F) * e;
				tail.zRot += (0.35F * Mth.sin(t * 0.15F)) * e;
			}
			case Nu.ARRODILLARSE -> {
				body.xRot += (0.3F) * e;
				body.y += (2.5F) * e;
				neck.y += (6F) * e;
				neck.xRot += (0.5F + 0.12F * Mth.sin(t * 0.45F)) * e;
				head.zRot += (0.3F * Mth.sin(t * 0.45F)) * e;
				rf.y += (6F) * e;
				lf.y += (6F) * e;
				rf.xRot += (1.45F) * e;
				lf.xRot += (1.45F) * e;
				tail.xRot += (0.8F + 0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case Nu.REVOLCARSE -> {
				body.y += (8F) * e;
				neck.y += (7.5F) * e;
				rf.y += (8.5F) * e;
				rf.xRot += (-1.5F) * e;
				rf.x += (-0.8F) * e;
				lf.y += (8.5F) * e;
				lf.xRot += (-1.5F) * e;
				lf.x += (0.8F) * e;
				rh.y += (8.5F) * e;
				rh.xRot += (-1.52F) * e;
				rh.x += (-0.8F) * e;
				lh.y += (8.5F) * e;
				lh.xRot += (-1.52F) * e;
				lh.x += (0.8F) * e;
				neck.xRot += (0.2F) * e;
				rf.xRot += (0.5F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.5F * Mth.sin(t * 0.45F + 2F)) * e;
				float ang = (1.1F + 0.8F * Mth.sin(t * 0.25F)) * e;
				rodar(neck, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; neck.zRot += ang * 0.5F;
			}
			case Nu.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				neck.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Nu.SACUDIR_CABEZA -> {
				head.yRot += (0.45F * Mth.sin(t * 2.4F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 1.7F)) * e;
				tail.zRot += (0.7F * Mth.sin(t * 1.6F)) * e;
				neck.yRot += (0.15F * Mth.sin(t * 2.4F)) * e;
			}
			default -> {}
		}
	}
}
