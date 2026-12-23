package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Geco tokay: grita su propio nombre. Sus movimientos están en tools/gen/movimientos.py. */
public class GecoTokayModel extends ReptilModel {
	public GecoTokayModel(final ModelPart root) {
		super(root, "geco_tokay");
		cria = 1.35F; miraArriba = 20F; miraLado = 40F;
	}
}
