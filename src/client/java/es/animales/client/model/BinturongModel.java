package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Binturong: melena negra y cola que agarra. Sus movimientos están en tools/gen/movimientos.py. */
public class BinturongModel extends AnimadoModel {
	public BinturongModel(final ModelPart root) {
		super(root, "binturong");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}
}
