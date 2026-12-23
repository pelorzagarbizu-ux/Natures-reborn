package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Gaviota: ladrona de bocadillos. Sus movimientos están en tools/gen/movimientos.py. */
public class GaviotaModel extends AnimadoModel {
	public GaviotaModel(final ModelPart root) {
		super(root, "gaviota");
		cria = 1.3F; miraArriba = 25F; miraLado = 55F;
		aletazo = 12F; planea = 0.6F;
	}
}
