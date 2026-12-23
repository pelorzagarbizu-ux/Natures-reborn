package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Gineta: fina, manchada y trepadora. Sus movimientos están en tools/gen/movimientos.py. */
public class GinetaModel extends AnimadoModel {
	public GinetaModel(final ModelPart root) {
		super(root, "gineta");
		cria = 1.4F; miraArriba = 30F; miraLado = 50F;
	}
}
