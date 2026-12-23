package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Coatí: hurga con la trompa, se yergue y se asea. Sus movimientos están en tools/gen/movimientos.py. */
public class CoatiModel extends AnimadoModel {
	public CoatiModel(final ModelPart root) {
		super(root, "coati");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
