package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Dik-dik: ojos enormes y patas de alambre. Sus movimientos están en tools/gen/movimientos.py. */
public class DikDikModel extends AnimadoModel {
	public DikDikModel(final ModelPart root) {
		super(root, "dik_dik");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}
}
