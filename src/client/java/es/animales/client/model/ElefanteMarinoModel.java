package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Elefante marino: la trompa y cuatro toneladas detrás. Sus movimientos están en tools/gen/movimientos.py. */
public class ElefanteMarinoModel extends AnimadoModel {
	public ElefanteMarinoModel(final ModelPart root) {
		super(root, "elefante_marino");
		cria = 1.3F; miraArriba = 18F; miraLado = 30F;
	}
}
