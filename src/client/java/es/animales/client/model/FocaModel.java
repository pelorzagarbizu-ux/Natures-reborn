package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

/** Foca: en tierra avanza como una oruga; en el agua, como un torpedo. Sus movimientos están en tools/gen/movimientos.py. */
public class FocaModel extends AnimadoModel {
	private final ModelPart trasera, cola;

	public FocaModel(final ModelPart root) {
		super(root, "foca");
		trasera = p("body", "tail"); cola = p("body", "tail", "tail_tip");
		estadoAndando = false;
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		float k = s.nadando ? 0F : Paso.suave(s.walkAnimationSpeed / 0.28F);
		if (k <= 0.001F) {
			return;
		}
		// en tierra la onda recorre todo el cuerpo: pecho arriba, panza adelante y empujón de la parte de atrás
		float f = s.walkAnimationPos * 1.1F, ola = Mth.sin(f), sube = Math.max(0F, ola);
		body.xRot -= (0.05F + 0.13F * ola) * k;
		body.y -= 0.9F * sube * k;
		head.y -= (0.9F * sube + 0.8F * Math.max(0F, ola)) * k;
		head.xRot += 0.10F * Mth.sin(f - 0.8F) * k;
		trasera.xRot += (0.05F + 0.26F * Mth.sin(f - 1.2F)) * k;
		cola.xRot += (0.12F + 0.24F * Mth.sin(f - 2.2F)) * k;
		rf.xRot -= 0.35F * Mth.cos(f) * k; lf.xRot -= 0.35F * Mth.cos(f) * k;
	}
}
