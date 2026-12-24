package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tiburón ballena: la cola va de lado a lado. Sus movimientos están en tools/gen/movimientos.py. */
public class TiburonBallenaModel extends CetaceoModel {
	public TiburonBallenaModel(final ModelPart root) {
		super(root, "tiburon_ballena");
		cria = 1.2F; miraArriba = 0F; miraLado = 8F;
	}
}
