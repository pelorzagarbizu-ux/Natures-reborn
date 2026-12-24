package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cangrejo araña gigante: zancos de tres piezas. Sus movimientos están en tools/gen/movimientos.py. */
public class CangrejoAranaModel extends ArtropodoModel {
	public CangrejoAranaModel(final ModelPart root) {
		super(root, "cangrejo_arana");
		cria = 1.2F; miraArriba = 8F; miraLado = 15F;
		zancada = 10F;
	}
}
