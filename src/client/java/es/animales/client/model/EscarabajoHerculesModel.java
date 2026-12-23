package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Escarabajo hércules: un tanque con cuernos. Sus movimientos están en tools/gen/movimientos.py. */
public class EscarabajoHerculesModel extends ArtropodoModel {
	public EscarabajoHerculesModel(final ModelPart root) {
		super(root, "escarabajo_hercules");
		cria = 1.2F; miraArriba = 6F; miraLado = 8F;
		zancada = 5F;
	}
}
