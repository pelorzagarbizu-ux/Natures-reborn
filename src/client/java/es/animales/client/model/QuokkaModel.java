package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Quokka: la sonrisa va de serie. Sus movimientos están en tools/gen/movimientos.py. */
public class QuokkaModel extends AnimadoModel {
	public QuokkaModel(final ModelPart root) {
		super(root, "quokka");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
