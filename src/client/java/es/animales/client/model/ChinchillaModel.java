package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Chinchilla: una nube con orejas. Sus movimientos están en tools/gen/movimientos.py. */
public class ChinchillaModel extends AnimadoModel {
	public ChinchillaModel(final ModelPart root) {
		super(root, "chinchilla");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
