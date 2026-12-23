package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Babirusa: colmillos por encima del morro. Sus movimientos están en tools/gen/movimientos.py. */
public class BabirusaModel extends AnimadoModel {
	public BabirusaModel(final ModelPart root) {
		super(root, "babirusa");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}
