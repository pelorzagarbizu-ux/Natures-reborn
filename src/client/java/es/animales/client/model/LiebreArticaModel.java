package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Liebre ártica: escucha de pie y huye a grandes saltos. Sus movimientos están en tools/gen/movimientos.py. */
public class LiebreArticaModel extends AnimadoModel {
	public LiebreArticaModel(final ModelPart root) {
		super(root, "liebre_artica");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
