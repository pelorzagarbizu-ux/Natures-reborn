package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Rana de cueva: croa con la garganta hinchada. Sus movimientos están en tools/gen/movimientos.py. */
public class RanaCuevaModel extends AnimadoModel {
	public RanaCuevaModel(final ModelPart root) {
		super(root, "rana_cueva");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}
