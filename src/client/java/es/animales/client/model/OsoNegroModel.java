package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Oso negro: se rasca en los troncos y se alza a mirar. Sus movimientos están en tools/gen/movimientos.py. */
@SuppressWarnings("unused")
public class OsoNegroModel extends AnimadoModel {
	public OsoNegroModel(final ModelPart root) {
		super(root, "oso_negro");
		cria = 1.35F; miraArriba = 20F; miraLado = 35F;
	}
}
