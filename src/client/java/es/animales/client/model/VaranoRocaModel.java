package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Varano de roca: se pone de pie para vigilar. Sus movimientos están en tools/gen/movimientos.py. */
public class VaranoRocaModel extends ReptilModel {
	public VaranoRocaModel(final ModelPart root) {
		super(root, "varano_roca");
		cria = 1.3F; miraArriba = 20F; miraLado = 40F;
	}
}
