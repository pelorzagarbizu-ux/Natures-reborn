package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Sepia: el volante no para quieto. Sus movimientos están en tools/gen/movimientos.py. */
public class SepiaModel extends CetaceoModel {
	public SepiaModel(final ModelPart root) {
		super(root, "sepia");
		cria = 1.2F; miraArriba = 0F; miraLado = 12F;
	}
}
