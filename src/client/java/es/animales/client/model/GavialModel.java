package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Gavial: morro de pinza. Sus movimientos están en tools/gen/movimientos.py. */
public class GavialModel extends ReptilModel {
	public GavialModel(final ModelPart root) {
		super(root, "gavial");
		cria = 1.3F; miraArriba = 20F; miraLado = 25F;
	}
}
