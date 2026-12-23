package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Hurón: baila su danza de guerra y duerme enroscado. Sus movimientos están en tools/gen/movimientos.py. */
public class HuronModel extends AnimadoModel {
	public HuronModel(final ModelPart root) {
		super(root, "huron");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
