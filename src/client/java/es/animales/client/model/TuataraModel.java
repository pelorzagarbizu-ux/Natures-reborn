package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Tuátara: cresta de abuelo. Sus movimientos están en tools/gen/movimientos.py. */
public class TuataraModel extends ReptilModel {
	public TuataraModel(final ModelPart root) {
		super(root, "tuatara");
		cria = 1.3F; miraArriba = 20F; miraLado = 35F;
	}
}
