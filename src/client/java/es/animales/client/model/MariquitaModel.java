package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Mariquita: abre las tapas y saca las alas. Sus movimientos están en tools/gen/movimientos.py. */
public class MariquitaModel extends ArtropodoModel {
	public MariquitaModel(final ModelPart root) {
		super(root, "mariquita");
		cria = 1.2F; miraArriba = 6F; miraLado = 8F;
		aletazo = 2F; planea = 0F; zancada = 2.5F;
	}
}
