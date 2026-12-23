package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cisne: elegante en el agua, patoso en tierra y con muy mal genio. Sus movimientos están en tools/gen/movimientos.py. */
public class CisneModel extends AnimadoModel {
	public CisneModel(final ModelPart root) {
		super(root, "cisne");
		cria = 1.3F; miraArriba = 25F; miraLado = 45F;
	}
}
