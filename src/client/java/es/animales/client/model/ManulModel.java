package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Manul: un cojín enfadado. Sus movimientos están en tools/gen/movimientos.py. */
public class ManulModel extends AnimadoModel {
	public ManulModel(final ModelPart root) {
		super(root, "manul");
		cria = 1.5F; miraArriba = 25F; miraLado = 45F;
	}
}
