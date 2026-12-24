package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Basilisco: tres velas en el lomo. Sus movimientos están en tools/gen/movimientos.py. */
public class BasiliscoModel extends ReptilModel {
	public BasiliscoModel(final ModelPart root) {
		super(root, "basilisco");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}
