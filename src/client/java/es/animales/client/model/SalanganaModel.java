package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Salangana: aletea deprisa y planea con alas de guadaña. Sus movimientos están en tools/gen/movimientos.py. */
public class SalanganaModel extends AnimadoModel {
	public SalanganaModel(final ModelPart root) {
		super(root, "salangana");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
		aletazo = 5F; planea = 0.55F;
	}
}
