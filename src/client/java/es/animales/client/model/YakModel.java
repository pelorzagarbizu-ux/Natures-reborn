package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Yak;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Yak: paso pesado; con jinete levanta la cabeza. */
public class YakModel extends Cuadrupedo4Model {
	private final ModelPart alforjas;

	public YakModel(final ModelPart root) {
		super(root);
		alforjas = p("body", "bags");
		ritmo = 0.6F; amp = 0.8F; topetazo = true;
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		alforjas.visible = s.valor[1] > 0.5F;
		if (s.valor[2] > 0) { head.xRot -= 0.25F; }
		float sac = progreso(s.especial[1], t, 24);
		if (sac >= 0) {   // se sacude la nieve de encima
			float e = campana(sac);
			body.zRot += Mth.sin(t * 2.2F) * 0.12F * e; head.zRot += Mth.sin(t * 2.2F + 1) * 0.3F * e; tail.zRot += Mth.sin(t * 2F) * 0.6F * e;
		}
		float res = progreso(s.especial[2], t, 30);
		if (res >= 0) { head.xRot -= 0.3F * campana(res); }   // resopla
		tail.zRot += Mth.sin(t * 0.12F) * 0.2F;
		if (s.accion != 0) {
			this.accion(s);
		}
	}

	/** Las posturas propias (generadas por tools/gen/acciones.py). */
	private void accion(final AnimalRenderState s) {
		float e = s.pesoAccion, t = s.edadAccion;
		head.yRot *= 1 - e;
		switch (s.accion) {
			case Yak.RUMIAR -> {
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
				head.xRot += (-0.1F + 0.06F * Mth.sin(t * 0.06F)) * e;
				head.yRot += (0.25F * Mth.sin(t * 0.04F)) * e;
				head.z += (0.25F * Mth.sin(t * 0.5F)) * e;
			}
			case Yak.REVOLCARSE -> {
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
				head.zRot += (0.4F) * e;
				rf.xRot += (0.4F * Mth.sin(t * 0.5F)) * e;
				lh.xRot += (0.4F * Mth.sin(t * 0.45F + 2F)) * e;
				float ang = (0.9F + 0.6F * Mth.sin(t * 0.22F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			case Yak.GRUNIR -> {
				head.xRot += (-0.75F + 0.08F * Mth.sin(t * 0.9F)) * e;
				head.y += (-2F) * e;
				body.xRot += (-0.04F) * e;
				tail.xRot += (0.9F + 0.2F * Mth.sin(t * 0.4F)) * e;
			}
			case Yak.HOZAR -> {
				head.xRot += (0.55F) * e;
				head.y += (2.5F) * e;
				head.yRot += (0.5F * Mth.sin(t * 0.2F)) * e;
				head.zRot += (0.25F * Mth.sin(t * 0.2F)) * e;
				rf.xRot += (-0.2F + 0.35F * Mth.sin(t * 0.4F)) * e;
				tail.zRot += (0.4F * Mth.sin(t * 0.12F)) * e;
			}
			case Yak.ESTIRARSE -> {
				body.xRot += (0.14F) * e;
				rf.xRot += (-0.75F) * e;
				lf.xRot += (-0.75F) * e;
				rf.y += (2F) * e;
				lf.y += (2F) * e;
				head.xRot += (-0.3F) * e;
				tail.xRot += (-0.4F + 0.1F * Mth.sin(t * 0.5F)) * e;
			}
			case Yak.SACUDIR_CABEZA -> {
				head.yRot += (0.45F * Mth.sin(t * 2.4F)) * e;
				head.zRot += (0.2F * Mth.sin(t * 1.7F)) * e;
				tail.zRot += (0.7F * Mth.sin(t * 1.6F)) * e;
			}
			default -> {}
		}
	}
}
