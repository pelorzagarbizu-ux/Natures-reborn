package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Ciervo almizclero: colmillos en vez de cuernos. Sus movimientos están en tools/gen/movimientos.py. */
public class CiervoAlmizcleroModel extends AnimadoModel {
	public CiervoAlmizcleroModel(final ModelPart root) {
		super(root, "ciervo_almizclero");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}
}
