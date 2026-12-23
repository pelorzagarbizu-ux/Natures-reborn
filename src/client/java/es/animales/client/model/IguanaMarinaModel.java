package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Iguana marina: toma el sol, estornuda sal y nada con la cola. Sus movimientos están en tools/gen/movimientos.py. */
public class IguanaMarinaModel extends ReptilModel {
	public IguanaMarinaModel(final ModelPart root) {
		super(root, "iguana_marina");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}
