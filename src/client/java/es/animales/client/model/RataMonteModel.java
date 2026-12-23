package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Rata de monte: siempre olisqueando. Sus movimientos están en tools/gen/movimientos.py. */
public class RataMonteModel extends AnimadoModel {
	public RataMonteModel(final ModelPart root) {
		super(root, "rata_monte");
		cria = 1.4F; miraArriba = 30F; miraLado = 45F;
	}
}
