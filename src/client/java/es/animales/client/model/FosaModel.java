package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Fosa: larga, baja y con cola de equilibrista. Sus movimientos están en tools/gen/movimientos.py. */
public class FosaModel extends AnimadoModel {
	public FosaModel(final ModelPart root) {
		super(root, "fosa");
		cria = 1.35F; miraArriba = 30F; miraLado = 50F;
	}
}
