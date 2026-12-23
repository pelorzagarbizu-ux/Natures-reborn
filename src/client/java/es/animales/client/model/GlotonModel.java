package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Glotón: pequeño y feroz. Sus movimientos están en tools/gen/movimientos.py. */
public class GlotonModel extends AnimadoModel {
	public GlotonModel(final ModelPart root) {
		super(root, "gloton");
		cria = 1.4F; miraArriba = 25F; miraLado = 40F;
	}
}
