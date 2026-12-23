package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Picozapato: una estatua con un zueco por pico. Sus movimientos están en tools/gen/movimientos.py. */
public class PicozapatoModel extends AnimadoModel {
	public PicozapatoModel(final ModelPart root) {
		super(root, "picozapato");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}
}
