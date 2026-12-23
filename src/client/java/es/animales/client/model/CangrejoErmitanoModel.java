package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cangrejo ermitaño: con la casa a cuestas. Sus movimientos están en tools/gen/movimientos.py. */
public class CangrejoErmitanoModel extends ArtropodoModel {
	public CangrejoErmitanoModel(final ModelPart root) {
		super(root, "cangrejo_ermitano");
		cria = 1.2F; miraArriba = 10F; miraLado = 12F;
		zancada = 4F;
	}
}
