package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cigüeña: crotora con la cabeza en la espalda. Sus movimientos están en tools/gen/movimientos.py. */
public class CiguenaModel extends AnimadoModel {
	public CiguenaModel(final ModelPart root) {
		super(root, "ciguena");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}
}
