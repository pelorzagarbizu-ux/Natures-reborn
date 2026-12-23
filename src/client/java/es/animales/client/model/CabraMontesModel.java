package es.animales.client.model;

import net.minecraft.client.model.geom.ModelPart;

/** Cabra montés: ramonea de pie, se rasca con los cuernos y trepa paredes. Sus movimientos están en tools/gen/movimientos.py. */
public class CabraMontesModel extends AnimadoModel {
	public CabraMontesModel(final ModelPart root) {
		super(root, "cabra_montes");
		cria = 1.35F; miraArriba = 30F; miraLado = 45F;
	}
}
