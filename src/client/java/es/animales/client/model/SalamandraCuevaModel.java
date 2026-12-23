package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Salamandra de cueva: un destello naranja en lo oscuro. Sus movimientos están en tools/gen/movimientos.py. */
public class SalamandraCuevaModel extends ReptilModel {
	public SalamandraCuevaModel(final ModelPart root) {
		super(root, "salamandra_cueva");
		cria = 1.35F; miraArriba = 20F; miraLado = 35F;
	}
}
