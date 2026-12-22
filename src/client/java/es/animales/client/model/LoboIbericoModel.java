package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.LoboIberico;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Lobo ibérico: aúlla de noche con el hocico al cielo; enfadado agacha la cabeza y pega las orejas. */
public class LoboIbericoModel extends Cuadrupedo4Model {

	public LoboIbericoModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		float a = progreso(s.especial[1], t, 80);
		if (a >= 0) {
			float e = entrada(a);
			head.xRot -= 1.0F * e; jaw.xRot += (0.3F + Mth.sin(t * 0.2F) * 0.1F) * e; body.xRot -= 0.15F * e;
			rh.xRot -= 0.8F * e; lh.xRot -= 0.8F * e; body.y += 1.5F * e;
		}
		if (s.agresivo) {
			head.xRot += 0.3F; head.y += 1F; re.zRot += 0.5F; le.zRot -= 0.5F; re.xRot += 0.5F; le.xRot += 0.5F; tail.xRot -= 0.3F;
			jaw.xRot += Math.max(0, Mth.sin(t * 0.3F)) * 0.15F;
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
			case LoboIberico.OLFATEAR -> {
				head.xRot += (0.8F + 0.1F * Mth.sin(t * 1.6F)) * e;
				head.y += (3F) * e;
				head.z += (-1F) * e;
				head.yRot += (0.6F * Mth.sin(t * 0.12F)) * e;
				body.xRot += (0.08F) * e;
				tail.zRot += (0.25F * Mth.sin(t * 0.4F)) * e;
			}
			case LoboIberico.VIGILAR -> {
				head.xRot += (-0.15F) * e;
				head.yRot += (0.9F * Mth.sin(t * 0.1F)) * e;
				re.yRot += (0.3F * Mth.sin(t * 0.3F)) * e;
				le.yRot += (0.3F * Mth.sin(t * 0.26F + 1.7F)) * e;
				tail.xRot += (-0.2F) * e;
			}
			case LoboIberico.RASCARSE -> {
				lh.xRot += (-1.3F + 0.5F * Mth.sin(t * 5F)) * e;
				head.zRot += (0.3F) * e;
				head.xRot += (0.25F) * e;
				body.zRot += (0.06F) * e;
				re.zRot += (0.2F * Mth.sin(t * 5F)) * e;
			}
			case LoboIberico.TUMBARSE -> {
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
				head.yRot += (0.15F * Mth.sin(t * 0.03F)) * e;
				body.yScale += (0.04F * Mth.sin(t * 0.08F)) * e;
				tail.xRot += (1F) * e;
				re.zRot += (0.12F * Mth.sin(t * 0.2F)) * e;
			}
			case LoboIberico.ESTIRARSE -> {
				rf.xRot += (-0.9F) * e;
				lf.xRot += (-0.9F) * e;
				head.xRot += (0.45F) * e;
				body.xRot += (0.3F) * e;
				tail.xRot += (0.5F) * e;
				jaw.xRot += (0.3F * Mth.sin(t * 0.5F)) * e;
			}
			case LoboIberico.REVOLCARSE -> {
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
				tail.zRot += (0.4F * Mth.sin(t * 0.4F)) * e;
				float ang = (1.1F + 0.8F * Mth.sin(t * 0.25F)) * e;
				rodar(head, body, ang); rodar(rf, body, ang); rodar(lf, body, ang); rodar(rh, body, ang); rodar(lh, body, ang);
				body.zRot += ang; head.zRot += ang * 0.5F;
			}
			default -> {}
		}
		this.rodillas(e);
	}
}
