package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Salamandra gigante china: lenta en tierra, sinuosa en el agua. Sus movimientos están en tools/gen/movimientos.py. */
public class SalamandraChinaModel extends ReptilModel {
	public SalamandraChinaModel(final ModelPart root) {
		super(root, "salamandra_china");
		cria = 1.3F; miraArriba = 12F; miraLado = 25F;
	}
}
