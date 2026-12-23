package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Facóquero: cola tiesa y colmillos en media luna. Sus movimientos están en tools/gen/movimientos.py. */
public class FacoqueroModel extends AnimadoModel {
	public FacoqueroModel(final ModelPart root) {
		super(root, "facoquero");
		cria = 1.3F; miraArriba = 25F; miraLado = 40F;
	}
}
