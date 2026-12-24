package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tarántula: ocho rodillas naranjas. Sus movimientos están en tools/gen/movimientos.py. */
public class TarantulaModel extends ArtropodoModel {
	public TarantulaModel(final ModelPart root) {
		super(root, "tarantula");
		cria = 1.2F; miraArriba = 6F; miraLado = 10F;
		zancada = 6F;
	}
}
