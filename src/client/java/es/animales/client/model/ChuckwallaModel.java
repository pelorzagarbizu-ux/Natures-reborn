package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Chuckwalla: se hincha para atascarse entre las rocas. Sus movimientos están en tools/gen/movimientos.py. */
public class ChuckwallaModel extends ReptilModel {
	public ChuckwallaModel(final ModelPart root) {
		super(root, "chuckwalla");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}
