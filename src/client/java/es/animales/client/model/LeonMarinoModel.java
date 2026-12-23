package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** León marino: camina sobre las aletas y vuela bajo el agua. Sus movimientos están en tools/gen/movimientos.py. */
public class LeonMarinoModel extends AnimadoModel {
	public LeonMarinoModel(final ModelPart root) {
		super(root, "leon_marino");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}
