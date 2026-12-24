package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cachalote: un tercio del animal es cabeza. Sus movimientos están en tools/gen/movimientos.py. */
public class CachaloteModel extends CetaceoModel {
	public CachaloteModel(final ModelPart root) {
		super(root, "cachalote");
		cria = 1.2F; miraArriba = 0F; miraLado = 8F;
	}
}
