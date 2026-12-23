package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Numbat: escarba termitas y se sienta a mirar. Sus movimientos están en tools/gen/movimientos.py. */
public class NumbatModel extends AnimadoModel {
	public NumbatModel(final ModelPart root) {
		super(root, "numbat");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
