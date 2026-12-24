package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Gamba mantis: las mazas van plegadas hasta que pega. Sus movimientos están en tools/gen/movimientos.py. */
public class GambaMantisModel extends ArtropodoModel {
	public GambaMantisModel(final ModelPart root) {
		super(root, "gamba_mantis");
		cria = 1.2F; miraArriba = 8F; miraLado = 12F;
		zancada = 3F;
	}
}
