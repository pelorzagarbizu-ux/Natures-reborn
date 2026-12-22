package es.animales.client.model;

import es.animales.client.render.AnimalRenderState;
import net.minecraft.client.model.geom.ModelPart;

/** Reno: escarba la nieve y retoza. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class RenoModel extends AnimadoModel {
	private final ModelPart rAnt, lAnt;

	public RenoModel(final ModelPart root) {
		super(root, "reno");
		rAnt = p("neck", "head", "right_antler"); lAnt = p("neck", "head", "left_antler");
		cria = 1.3F; miraArriba = 20F; miraLado = 40F;
	}

	@Override
	protected void extra(final AnimalRenderState s) {
		rAnt.visible = lAnt.visible = !s.isBaby;
	}
}
