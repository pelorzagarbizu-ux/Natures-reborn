package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Marmota: centinela que silba al ver peligro. Sus movimientos están en tools/gen/movimientos.py. */
public class MarmotaModel extends AnimadoModel {
	public MarmotaModel(final ModelPart root) {
		super(root, "marmota");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}
}
