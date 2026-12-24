package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Insecto palo: una ramita con seis ramitas. Sus movimientos están en tools/gen/movimientos.py. */
public class InsectoPaloModel extends ArtropodoModel {
	public InsectoPaloModel(final ModelPart root) {
		super(root, "insecto_palo");
		cria = 1.2F; miraArriba = 8F; miraLado = 12F;
		zancada = 6F;
	}
}
