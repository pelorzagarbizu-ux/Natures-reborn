package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import es.animales.entity.IguanaMarina;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Iguana marina: patas abiertas como un lagarto, toma el sol aplastada y estornuda sal. */
public class IguanaMarinaModel extends Cuadrupedo4Model {
	private final ModelPart tailTip;

	public IguanaMarinaModel(final ModelPart root) {
		super(root);
		ritmo = 1.0F; pasta = false;
		tailTip = p("body", "tail", "tail_tip");
	}

	@Override
	protected void extra(final AnimalRenderState s, final float t) {
		body.yRot += Mth.cos(s.walkAnimationPos * 1.0F) * 0.15F * s.walkAnimationSpeed;
		tail.yRot += Mth.cos(s.walkAnimationPos * 1.0F) * 0.3F * s.walkAnimationSpeed;
		tailTip.yRot += Mth.cos(s.walkAnimationPos * 1.0F - 1F) * 0.35F * s.walkAnimationSpeed + Mth.sin(t * 0.11F - 1F) * 0.1F;
		float sol = progreso(s.especial[1], t, 200);
		if (sol >= 0) { float e = entrada(sol); body.y += 1.5F * e; head.y += 1.5F * e; head.xRot -= 0.3F * e; }
		float est = progreso(s.especial[2], t, 14);
		if (est >= 0) { head.xRot -= 0.5F * campana(est); }
		float n = s.valor[1];
		if (n > 0) {   // nada con la cola, patas pegadas
			rf.xRot = 1.2F * n; lf.xRot = 1.2F * n; rh.xRot = 1.2F * n; lh.xRot = 1.2F * n;
			tail.yRot += Mth.sin(t * 0.4F) * 0.6F * n; tailTip.yRot += Mth.sin(t * 0.4F - 1.2F) * 0.7F * n; body.yRot += Mth.sin(t * 0.4F + 1) * 0.15F * n;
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
			case IguanaMarina.CABECEO -> {
				head.xRot += (-0.1F + 0.45F * Mth.sin(t * 3F)) * e;
				head.y += (-0.8F) * e;
				rf.xRot += (-0.15F) * e;
				lf.xRot += (-0.15F) * e;
			}
			case IguanaMarina.ESCANEAR -> {
				head.yRot += (0.8F * Mth.sin(t * 1F)) * e;
				head.xRot += (-0.15F) * e;
				body.yRot += (0.08F * Mth.sin(t * 1F + 0.8F)) * e;
			}
			case IguanaMarina.BOSTEZAR -> {
				jaw.xRot += (0.6F + 0.08F * Mth.sin(t * 1.2F)) * e;
				head.xRot += (-0.3F) * e;
			}
			case IguanaMarina.RASCARSE -> {
				rh.xRot += (-0.5F + 0.5F * Mth.sin(t * 2.8F)) * e;
				body.zRot += (0.06F) * e;
				head.yRot += (0.4F) * e;
			}
			case IguanaMarina.ESTIRAR_COLA -> {
				tail.xRot += (-0.35F) * e;
				tail.yRot += (0.3F * Mth.sin(t * 1F)) * e;
				tailTip.yRot += (0.4F * Mth.sin(t * 1F + -1F)) * e;
				head.xRot += (-0.2F) * e;
			}
			default -> {}
		}
	}
}
