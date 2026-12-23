package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Águila: vigila a tirones, planea y cae en picado con las garras por delante. Sus movimientos están en tools/gen/movimientos.py. */
public class AguilaModel extends AnimadoModel {
	public AguilaModel(final ModelPart root) {
		super(root, "aguila");
		cria = 1.3F; miraArriba = 25F; miraLado = 55F;
		aletazo = 15F; planea = 0.6F;
	}
}
