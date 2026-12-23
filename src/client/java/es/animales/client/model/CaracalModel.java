package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Caracal: escucha con sus pinceles y salta a manotear pájaros. Sus movimientos están en tools/gen/movimientos.py. */
public class CaracalModel extends AnimadoModel {
	public CaracalModel(final ModelPart root) {
		super(root, "caracal");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
