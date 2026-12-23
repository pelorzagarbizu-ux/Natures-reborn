package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Beluga: puede girar el cuello, así que mira más a los lados. Sus movimientos están en tools/gen/movimientos.py. */
public class BelugaModel extends CetaceoModel {
	public BelugaModel(final ModelPart root) {
		super(root, "beluga");
		cria = 1.2F; miraArriba = 0F; miraLado = 30F;
	}
}
