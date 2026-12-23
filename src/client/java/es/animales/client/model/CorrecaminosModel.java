package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Correcaminos: rayas y prisa. Sus movimientos están en tools/gen/movimientos.py. */
public class CorrecaminosModel extends AnimadoModel {
	public CorrecaminosModel(final ModelPart root) {
		super(root, "correcaminos");
		cria = 1.3F; miraArriba = 25F; miraLado = 50F;
	}
}
