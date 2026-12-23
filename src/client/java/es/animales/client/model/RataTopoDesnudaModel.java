package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Rata topo desnuda: roe, cava y se amontona. Sus movimientos están en tools/gen/movimientos.py. */
public class RataTopoDesnudaModel extends AnimadoModel {
	public RataTopoDesnudaModel(final ModelPart root) {
		super(root, "rata_topo_desnuda");
		cria = 1.35F; miraArriba = 25F; miraLado = 45F;
	}
}
