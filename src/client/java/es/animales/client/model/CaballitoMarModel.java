package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Caballito de mar: siempre de pie. Sus movimientos están en tools/gen/movimientos.py. */
public class CaballitoMarModel extends AnimadoModel {
	public CaballitoMarModel(final ModelPart root) {
		super(root, "caballito_mar");
		cria = 1.2F; miraArriba = 15F; miraLado = 35F;
	}
}
