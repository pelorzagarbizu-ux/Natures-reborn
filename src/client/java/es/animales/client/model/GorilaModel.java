package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Gorila: se golpea el pecho, come sentado y otea de pie. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class GorilaModel extends AnimadoModel {
	public GorilaModel(final ModelPart root) {
		super(root, "gorila");
		cria = 1.3F; miraArriba = 25F; miraLado = 45F;
	}
}
