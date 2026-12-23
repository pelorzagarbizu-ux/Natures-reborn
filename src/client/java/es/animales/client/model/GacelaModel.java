package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Gacela: bota con las patas tiesas y vigila. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class GacelaModel extends AnimadoModel {
	public GacelaModel(final ModelPart root) {
		super(root, "gacela");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
