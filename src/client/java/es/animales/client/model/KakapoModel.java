package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Kakapo: un cojín con pico. Sus movimientos están en tools/gen/movimientos.py. */
public class KakapoModel extends AnimadoModel {
	public KakapoModel(final ModelPart root) {
		super(root, "kakapo");
		cria = 1.25F; miraArriba = 25F; miraLado = 55F;
	}
}
