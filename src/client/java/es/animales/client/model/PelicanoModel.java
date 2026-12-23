package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Pelícano: pesca a cucharadas. Sus movimientos están en tools/gen/movimientos.py. */
public class PelicanoModel extends AnimadoModel {
	public PelicanoModel(final ModelPart root) {
		super(root, "pelicano");
		cria = 1.3F; miraArriba = 20F; miraLado = 45F;
	}
}
