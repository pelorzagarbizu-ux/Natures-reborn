package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Morsa: tonel con colmillos, siesta y abanico incluidos. Sus movimientos están en tools/gen/movimientos.py. */
public class MorsaModel extends AnimadoModel {
	public MorsaModel(final ModelPart root) {
		super(root, "morsa");
		cria = 1.3F; miraArriba = 18F; miraLado = 30F;
	}
}
