package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cocodrilo: tronco que acecha, muerde y gira sobre sí mismo. Sus movimientos están en tools/gen/movimientos.py. */
public class CocodriloModel extends ReptilModel {
	public CocodriloModel(final ModelPart root) {
		super(root, "cocodrilo");
		cria = 1.3F; miraArriba = 20F; miraLado = 25F;
	}
}
