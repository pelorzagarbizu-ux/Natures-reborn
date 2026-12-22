package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Hipopótamo: bosteza a boca abierta y gira la cola como un ventilador. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class HipopotamoModel extends AnimadoModel {
	public HipopotamoModel(final ModelPart root) {
		super(root, "hipopotamo");
		cria = 1.35F; miraArriba = 15F; miraLado = 30F;
	}
}
