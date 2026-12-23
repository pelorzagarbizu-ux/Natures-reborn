package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Musaraña de cueva: todo lo hace deprisa. Sus movimientos están en tools/gen/movimientos.py. */
public class MusaranaCuevaModel extends AnimadoModel {
	public MusaranaCuevaModel(final ModelPart root) {
		super(root, "musarana_cueva");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}
