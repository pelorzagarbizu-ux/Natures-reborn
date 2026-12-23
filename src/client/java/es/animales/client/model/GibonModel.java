package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Gibón: canta de pie, come sentado y se mece con los brazos en alto. Sus movimientos están en tools/gen/movimientos.py. */
public class GibonModel extends AnimadoModel {
	public GibonModel(final ModelPart root) {
		super(root, "gibon");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}
}
