package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Buey almizclero: una manta con cuernos. Sus movimientos están en tools/gen/movimientos.py. */
public class BueyAlmizcleroModel extends AnimadoModel {
	public BueyAlmizcleroModel(final ModelPart root) {
		super(root, "buey_almizclero");
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}
}
