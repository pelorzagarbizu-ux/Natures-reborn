package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cuervo: negro con brillos. Sus movimientos están en tools/gen/movimientos.py. */
public class CuervoModel extends AnimadoModel {
	public CuervoModel(final ModelPart root) {
		super(root, "cuervo");
		cria = 1.3F; miraArriba = 25F; miraLado = 55F;
		aletazo = 11F; planea = 0.4F;
	}
}
