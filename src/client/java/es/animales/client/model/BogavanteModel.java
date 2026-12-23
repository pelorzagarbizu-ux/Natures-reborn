package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Bogavante: camina por el fondo con las pinzas por delante. Sus movimientos están en tools/gen/movimientos.py. */
public class BogavanteModel extends ArtropodoModel {
	public BogavanteModel(final ModelPart root) {
		super(root, "bogavante");
		cria = 1.2F; miraArriba = 8F; miraLado = 12F;
		zancada = 4F;
	}
}
