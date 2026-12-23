package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Orangután: se peina, se huele los dedos, bosteza, trepa y se tapa la cabeza cuando llueve. Sus movimientos están en tools/gen/movimientos.py. */
public class OrangutanModel extends AnimadoModel {
	public OrangutanModel(final ModelPart root) {
		super(root, "orangutan");
		cria = 1.3F; miraArriba = 25F; miraLado = 45F;
	}
}
