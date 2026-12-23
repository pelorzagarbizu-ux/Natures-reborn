package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Geco de cueva: anda de puntillas entre las rocas. Sus movimientos están en tools/gen/movimientos.py. */
public class GecoCuevaModel extends ReptilModel {
	public GecoCuevaModel(final ModelPart root) {
		super(root, "geco_cueva");
		cria = 1.35F; miraArriba = 20F; miraLado = 40F;
	}
}
