package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Monstruo de Gila: gordito y tranquilo. Sus movimientos están en tools/gen/movimientos.py. */
public class MonstruoGilaModel extends ReptilModel {
	public MonstruoGilaModel(final ModelPart root) {
		super(root, "monstruo_gila");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}
