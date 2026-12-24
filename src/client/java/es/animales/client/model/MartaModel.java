package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Marta: larga, elástica y con babero. Sus movimientos están en tools/gen/movimientos.py. */
public class MartaModel extends AnimadoModel {
	public MartaModel(final ModelPart root) {
		super(root, "marta");
		cria = 1.3F; miraArriba = 30F; miraLado = 55F;
	}
}
