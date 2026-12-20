package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.Lemur;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Lémur: cola anillada en alto, toma el sol con los brazos abiertos y se desplaza dando saltitos de lado. */
public class LemurModel extends Primate4Model {

	public LemurModel(final ModelPart root) {
		super(root);

	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		tail.xRot += 0.05F + Mth.sin(t * 0.1F) * 0.08F;
		float sol = progreso(s.especial[1], t, 160);
		if (sol >= 0) {
			float e = entrada(sol);
			body.y += 4F * e; body.xRot -= 0.9F * e; head.y += 3F * e; head.xRot -= 0.4F * e;
			ra.zRot += 1.2F * e; la.zRot -= 1.2F * e; ra.y += 2F * e; la.y += 2F * e;
			rl.xRot -= 1.5F * e; ll.xRot -= 1.5F * e; rl.zRot += 0.4F * e; ll.zRot -= 0.4F * e; rl.y += 3F * e; ll.y += 3F * e;
		}
		float lado = s.valor[1];
		if (lado > 0) {   // saltitos de lado, brazos arriba
			float b = Math.abs(Mth.sin(t * 0.6F));
			body.y -= 3F * b * lado; head.y -= 3F * b * lado; rl.y -= 3F * b * lado; ll.y -= 3F * b * lado;
			ra.y -= 3F * b * lado; la.y -= 3F * b * lado;
			body.xRot -= 0.9F * lado; ra.xRot -= 2.4F * lado; la.xRot -= 2.4F * lado;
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
			case Lemur.LIMPIARSE_CARA -> {
				ra.xRot += (-2F + 0.35F * Mth.sin(t * 6F)) * e;
				la.xRot += (-2F + -0.35F * Mth.sin(t * 6F)) * e;
				head.xRot += (0.2F) * e;
				body.xRot += (-0.2F) * e;
			}
			case Lemur.SACUDIR_COLA -> {
				tail.zRot += (0.35F * Mth.sin(t * 3F)) * e;
				head.zRot += (0.1F * Mth.sin(t * 3F + 1F)) * e;
			}
			case Lemur.OLFATEAR -> {
				head.xRot += (-0.15F + 0.12F * Mth.sin(t * 4F)) * e;
				head.yRot += (0.35F * Mth.sin(t * 0.8F)) * e;
			}
			case Lemur.MOVER_OREJAS -> {
				re.zRot += (0.35F * Mth.sin(t * 4F)) * e;
				le.zRot += (-0.35F * Mth.sin(t * 4F + 1.5F)) * e;
				head.yRot += (0.2F * Mth.sin(t * 0.7F)) * e;
			}
			case Lemur.ESTIRARSE -> {
				ra.xRot += (-1.6F) * e;
				la.xRot += (-1.6F) * e;
				head.xRot += (-0.35F) * e;
				body.xRot += (0.15F) * e;
				tail.xRot += (0.25F) * e;
			}
			case Lemur.ALERTA -> {
				head.yRot += (0.8F * Mth.sin(t * 0.7F)) * e;
				tail.xRot += (0.4F + 0.05F * Mth.sin(t * 2F)) * e;
				body.xRot += (-0.1F) * e;
			}
			default -> {}
		}
	}
}
