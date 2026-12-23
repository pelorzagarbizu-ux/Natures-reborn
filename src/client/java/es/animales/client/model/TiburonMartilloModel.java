package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tiburón martillo: la cola va de lado a lado, como la de los peces. Sus movimientos están en tools/gen/movimientos.py. */
public class TiburonMartilloModel extends CetaceoModel {
	public TiburonMartilloModel(final ModelPart root) {
		super(root, "tiburon_martillo");
		cria = 1.2F; miraArriba = 0F; miraLado = 10F;
	}
}
